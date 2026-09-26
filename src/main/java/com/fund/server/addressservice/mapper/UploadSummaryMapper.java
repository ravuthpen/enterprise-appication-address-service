package com.fund.server.addressservice.mapper;


import com.fund.server.addressservice.dto.UploadSummary;
import com.fund.server.addressservice.service.helper.ImportAccumulator;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UploadSummaryMapper {
    UploadSummary toUploadSummary(ImportAccumulator accumulator);
}
