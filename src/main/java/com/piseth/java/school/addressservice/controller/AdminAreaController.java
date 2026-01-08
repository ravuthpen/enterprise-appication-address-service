package com.piseth.java.school.addressservice.controller;


import com.piseth.java.school.addressservice.domain.enumeration.AdminLevel;
import com.piseth.java.school.addressservice.dto.AdminAreaCreateRequest;
import com.piseth.java.school.addressservice.dto.AdminAreaResponse;
import com.piseth.java.school.addressservice.dto.AdminAreaSlimResponse;
import com.piseth.java.school.addressservice.dto.AdminAreaUpdateRequest;
import com.piseth.java.school.addressservice.service.AdminAreaService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("api/admin-areas")
@RequiredArgsConstructor
public class AdminAreaController {

    private final AdminAreaService service;

    // function create we use mono
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Mono<AdminAreaResponse> create(@RequestBody AdminAreaCreateRequest request){
        return service.create(request);
    }

    @GetMapping("/{code}")
    public Mono<AdminAreaResponse> get(@PathVariable String code){
        return service.get(code);
    }

    //get list
    @GetMapping
    public Flux<AdminAreaResponse> list(
            @RequestParam(required = false)AdminLevel level,
            @RequestParam(required = false) String parentCode
            ){
        return service.list(level, parentCode);

    }

    @GetMapping("/slim")
    public Flux<AdminAreaSlimResponse> listSlim(
            @RequestParam(required = false)AdminLevel level,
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
    public Mono<AdminAreaResponse> update(@PathVariable String code, @RequestBody AdminAreaUpdateRequest request){
        return service.update(code, request);
    }
}
