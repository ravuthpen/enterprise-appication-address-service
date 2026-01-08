package com.piseth.java.school.addressservice.service;

import com.piseth.java.school.addressservice.dto.ParsedRow;
import org.springframework.http.codec.multipart.FilePart;
import reactor.core.publisher.Flux;

public interface ExcelAdminAreaParser {

   Flux<ParsedRow> parse(FilePart file);
}
