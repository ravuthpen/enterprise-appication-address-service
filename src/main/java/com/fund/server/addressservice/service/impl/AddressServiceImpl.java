package com.fund.server.addressservice.service.impl;

import com.fund.server.addressservice.domain.Address;
import com.fund.server.addressservice.domain.enumeration.AddressLevel;
import com.fund.server.addressservice.dto.*;
import com.fund.server.addressservice.exception.AddressNotFoundException;
import com.fund.server.addressservice.exception.ChildrenExistsException;
import com.fund.server.addressservice.exception.DuplicateAddressException;
import com.fund.server.addressservice.exception.ParentNotFoundException;
import com.fund.server.addressservice.mapper.AddressMapper;
import com.fund.server.addressservice.repository.AddressRepository;
import com.fund.server.addressservice.service.AddressService;
import com.fund.server.addressservice.validator.AddressValidator;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.Objects;

@Service
@RequiredArgsConstructor
public class AddressServiceImpl implements AddressService {

    private final AddressRepository repository;
    private final AddressValidator validator;
    private final AddressMapper mapper;

    //sort by code
    private static final Sort DEFAULT_SORT = Sort.by(Sort.Direction.ASC, "code");

    /*
   map from dto to entity
   basic validation
   => checkParentCodeExists
   => ensureCodeIsUnique
   => save
   => map to response (optional)
   * */

    @Override
    public Mono<AddressResponse> create(AddressCreateRequest dto) {
        return Mono.fromCallable(()->{
            final Address candidate = mapper.toEntity(dto);
            validator.validator(candidate);
            return candidate;
        }).flatMap(candidate ->{
            return Mono.when(checkParentCodeExists(candidate), ensureCodeIsUnique(candidate))
                    .thenReturn(candidate)
                    .flatMap(repository::save)
                    .map(mapper::toResponse)
            ;
        });
    }

    //checkParentCodeExists
    private Mono<Void> checkParentCodeExists(final Address candidate){
        if(candidate.getLevel() == AddressLevel.PROVINCE){
            return Mono.empty();
        }
        return repository.existsById(candidate.getParentCode())
                .flatMap(exists ->{
                    if(exists){
                        return Mono.empty();
                    }else {
                        return Mono.error(new ParentNotFoundException(candidate.getParentCode()));
                    }
                });


    }

    //ensureCodeIsUnique
    private Mono<Void> ensureCodeIsUnique(final Address candidate){
        return repository.existsById(candidate.getCode())
                .flatMap(exists->{
                    if(exists){
                        return Mono.error(new DuplicateAddressException(candidate.getCode()));
                    }else {
                        return Mono.empty();
                    }
                });
    }

    // get by code
    @Override
    public Mono<AddressResponse> get(String code) {
        return repository.findById(code)
                .switchIfEmpty(Mono.error(new AddressNotFoundException(code)))
                .map(mapper::toResponse);
    }

    //deleted
    //1. exist
    //2. no children
    @Override
    public Mono<Void> delete(String code) {
        return repository.existsById(code)
                .flatMap(exists ->{
                    if(!exists){
                        return Mono.error(new AddressNotFoundException(code));
                    }
                    return repository.existsByParentCode(code)
                            .flatMap(hasChildren->{
                                if(hasChildren){
                                    return Mono.error(new ChildrenExistsException(code));
                                }
                                return repository.deleteById(code);
                            });

                });
    }

    @Override
    public Mono<AddressResponse> update(String code, AddressUpdateRequest dto) {
        return repository.findById(code)
                .switchIfEmpty(Mono.error(new AddressNotFoundException(code)))
                .flatMap(entity->{
                    mapper.update(entity, dto);
                    return repository.save(entity);
                })
                .map(mapper::toResponse)
        ;
    }

    @Override
    public Flux<AddressResponse> list(AddressLevel level, String parentCode) {

        final boolean hasLevel =Objects.nonNull(level);
        final boolean hasParent = StringUtils.hasText(parentCode);

        if(hasLevel && hasParent){
            return repository.findByLevelAndParentCode(level,parentCode,DEFAULT_SORT)
                    .map(mapper::toResponse);
        }
        if(hasLevel){
            return repository.findByLevel(level, DEFAULT_SORT)
                    .map(mapper::toResponse);
        }
        if(hasParent){
            return repository.findByParentCode(parentCode,DEFAULT_SORT)
                    .map(mapper::toResponse);
        }

        return repository.findAll(DEFAULT_SORT).map(mapper::toResponse);
    }

    @Override
    public Flux<AddressSlimResponse> listSlim(AddressLevel level, String parentCode) {

        final boolean hasLevel =Objects.nonNull(level);
        final boolean hasParent = StringUtils.hasText(parentCode);

        if(hasLevel && hasParent){
            return repository.findByLevelAndParentCode(level,parentCode,DEFAULT_SORT)
                    .map(mapper::toSlimResponse);
        }
        if(hasLevel){
            return repository.findByLevel(level, DEFAULT_SORT)
                    .map(mapper::toSlimResponse);
        }
        if(hasParent){
            return repository.findByParentCode(parentCode,DEFAULT_SORT)
                    .map(mapper::toSlimResponse);
        }

        return repository.findAll(DEFAULT_SORT).map(mapper::toSlimResponse);
    }
}
