package com.fund.server.addressservice.service.impl;

import com.fund.server.addressservice.domain.Address;
import com.fund.server.addressservice.domain.enumeration.Outcome;
import com.fund.server.addressservice.dto.*;
import com.fund.server.addressservice.mapper.AddressMapper;
import com.fund.server.addressservice.mapper.ParsedRowMapper;
import com.fund.server.addressservice.mapper.UploadSummaryMapper;
import com.fund.server.addressservice.service.AddressImportService;
import com.fund.server.addressservice.service.AddressService;
import com.fund.server.addressservice.service.ExcelAddressParser;
import com.fund.server.addressservice.service.helper.ImportAccumulator;
import com.fund.server.addressservice.service.helper.RowErrorClassifier;
import com.fund.server.addressservice.validator.AddressValidator;
import lombok.RequiredArgsConstructor;
import org.springframework.http.codec.multipart.FilePart;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class AddressImportServiceImpl implements AddressImportService {
    private final ExcelAddressParser parser;
    private final ParsedRowMapper parsedRowMapper;
    private final AddressMapper addressMapper;
    private final AddressValidator validator;
    private final AddressService addressService;
    private final RowErrorClassifier rowErrorClassifier;
    private final UploadSummaryMapper uploadSummaryMapper;
    @Override
    public Mono<UploadSummary> importExcel(FilePart file, boolean dryRun) {

        return parser.parse(file)
                .sort(ParsedRow.BY_DEPTH)
                .concatMap(row -> handleRow(row, dryRun))
                .reduce(new ImportAccumulator(), ImportAccumulator::accumulate)
                .map(uploadSummaryMapper::toUploadSummary);


    }
    private Mono<RowResult> handleRow(final ParsedRow row, boolean dryRun){

        AddressCreateRequest createRequest = parsedRowMapper.toCreateRequest(row);
        return validate(createRequest)
                .then(maybeCreate(createRequest, dryRun))
                .map(ok -> RowResult.inserted())
                .onErrorResume(ex->{
                    final Outcome outcome = rowErrorClassifier.classify(ex);
                    final String msg = rowErrorClassifier.safeMessage(ex);
                    RowError error = new RowError(row.lineNumber(), row.code(), msg);
                    return Mono.just(RowResult.error(outcome,error));
                });

    }
    private Mono<Boolean> maybeCreate(final AddressCreateRequest req, boolean dryRun){
        if(dryRun){
            return Mono.just(Boolean.TRUE);
        }
        return addressService.create(req)
                .thenReturn(Boolean.TRUE);
    }

    private Mono<Void> validate(final AddressCreateRequest req){
        return Mono.fromRunnable(()->{
            Address address = addressMapper.toEntity(req);
            validator.validator(address);

        });
    }
}
