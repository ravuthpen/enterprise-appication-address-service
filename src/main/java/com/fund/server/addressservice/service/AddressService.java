package com.fund.server.addressservice.service;

import com.fund.server.addressservice.domain.enumeration.AdminLevel;
import com.fund.server.addressservice.dto.AdminAreaCreateRequest;
import com.fund.server.addressservice.dto.AdminAreaResponse;
import com.fund.server.addressservice.dto.AdminAreaSlimResponse;
import com.fund.server.addressservice.dto.AdminAreaUpdateRequest;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface AdminAreaService {

    Mono<AdminAreaResponse> create(AdminAreaCreateRequest dto);
    Mono<AdminAreaResponse> get(String code);
    Mono<Void> delete(String code);
    Mono<AdminAreaResponse> update(String code, AdminAreaUpdateRequest dto);

    //response when user get list
    Flux<AdminAreaResponse> list(AdminLevel level, String parentCode);
    Flux<AdminAreaSlimResponse> listSlim(AdminLevel level, String parentCode);
}
