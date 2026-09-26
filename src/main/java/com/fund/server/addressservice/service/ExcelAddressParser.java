package com.fund.server.addressservice.service;

import com.fund.server.addressservice.dto.ParsedRow;
import org.springframework.http.codec.multipart.FilePart;
import reactor.core.publisher.Flux;

public interface ExcelAdminAreaParser {

   Flux<ParsedRow> parse(FilePart file);
}
