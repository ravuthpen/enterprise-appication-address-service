package com.fund.server.addressservice.controller;


import com.fund.server.addressservice.domain.enumeration.AddressLevel;
import com.fund.server.addressservice.dto.*;
import com.fund.server.addressservice.service.AddressService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("api/v1/address")
@RequiredArgsConstructor
public class AddressController {

    private final AddressService service;

    // function create we use mono
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Mono<AddressResponse> create(@RequestBody AddressCreateRequest request){
        return service.create(request);
    }

    @GetMapping("/{code}")
    public Mono<AddressResponse> get(@PathVariable String code){
        return service.get(code);
    }

    //get list
    @GetMapping
    public Flux<AddressResponse> list(
            @RequestParam(required = false) AddressLevel level,
            @RequestParam(required = false) String parentCode
            ){
        return service.list(level, parentCode);

    }

    @GetMapping("/slim")
    public Flux<AddressSlimResponse> listSlim(
            @RequestParam(required = false) AddressLevel level,
            @RequestParam(required = false) String parentCode
    ){
        return service.listSlim(level, parentCode);

    }

    @DeleteMapping("/{code}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public Mono<Void> delete(@PathVariable String code){
        return service.delete(code);
    }

    @PutMapping("/{code}")
    @ResponseStatus(HttpStatus.OK)
    public Mono<AddressResponse> update(@PathVariable String code, @RequestBody AddressUpdateRequest request){
        return service.update(code, request);
    }
}
