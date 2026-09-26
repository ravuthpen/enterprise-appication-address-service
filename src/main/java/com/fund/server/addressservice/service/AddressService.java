package com.fund.server.addressservice.service;

import com.fund.server.addressservice.domain.enumeration.AddressLevel;
import com.fund.server.addressservice.dto.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface AddressService {

    Mono<AddressResponse> create(AddressCreateRequest dto);
    Mono<AddressResponse> get(String code);
    Mono<Void> delete(String code);
    Mono<AddressResponse> update(String code, AddressUpdateRequest dto);

    //response when user get list
    Flux<AddressResponse> list(AddressLevel level, String parentCode);
    Flux<AddressSlimResponse> listSlim(AddressLevel level, String parentCode);
}
