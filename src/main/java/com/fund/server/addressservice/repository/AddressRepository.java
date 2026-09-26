package com.fund.server.addressservice.repository;

import com.fund.server.addressservice.domain.Address;
import com.fund.server.addressservice.domain.enumeration.AddressLevel;
import org.springframework.data.domain.Sort;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface AddressRepository extends ReactiveMongoRepository<Address, String> {


    Flux<Address> findByLevel(AddressLevel level, Sort sort);   // find by admin level
    Flux<Address> findByParentCode(String parentCode, Sort sort); // find by parent code
    Flux<Address> findByLevelAndParentCode(AddressLevel level, String parentCode, Sort sort); // find by level and parent code
    Mono<Boolean> existsByParentCode(String parentCode);

    // projection
    @Query(value = "{'level: ?0'}",
            fields = "{'code':1, 'level':1, 'parentCode':1, 'nameEn':1}")
    Flux<Address> findSlimByLevel(AddressLevel level, Sort sort);
    @Query(value = "{'parentCode': ?0",
            fields = "{'code':1, 'level':1, 'parentCode':1, 'nameEn':1}")
    Flux<Address> findSlimByParentCode(String parentCode, Sort sort); // find by parent code
    @Query(value = "{'level': ?0, 'parentCode': ?1}",
            fields = "{'code':1, 'level':1, 'parentCode':1, 'nameEn':1}")
    Flux<Address> findSlimByLevelAndParentCode(AddressLevel level, String parentCode, Sort sort); // find by level and parent code

    @Query(value = "{}", fields = "{'code':1, 'level':1, 'parentCode':1, 'nameEn':1}")
    Flux<Address> findSlimAll(Sort sort);



}
