package com.fund.server.addressservice.controller;


import com.fund.server.addressservice.dto.UploadSummary;
import com.fund.server.addressservice.service.AddressImportService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.codec.multipart.FilePart;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/admin-areas")
@RequiredArgsConstructor
public class AddressUploadController {

    private final AddressImportService adminAreaImportService;

    @PostMapping(value = "/upload-excel", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @ResponseStatus(HttpStatus.OK)
    public Mono<UploadSummary> uploadExcel(@RequestPart("file") final FilePart file,
                                           @RequestParam(defaultValue = "false") final boolean dryRun){

        return adminAreaImportService.importExcel(file, dryRun);
    }
}
