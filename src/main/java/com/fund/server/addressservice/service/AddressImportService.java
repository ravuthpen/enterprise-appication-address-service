package com.fund.server.addressservice.service;

import com.fund.server.addressservice.dto.UploadSummary;
import org.springframework.http.codec.multipart.FilePart;
import reactor.core.publisher.Mono;

public interface AdminAreaImportService {
    Mono<UploadSummary> importExcel(FilePart file, boolean dryRun);
}
