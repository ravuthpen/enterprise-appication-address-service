package com.piseth.java.school.addressservice.repository;

import com.piseth.java.school.addressservice.domain.AdminArea;
import com.piseth.java.school.addressservice.domain.enumeration.AdminLevel;
import org.springframework.data.domain.Sort;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface AdminAreaRepository extends ReactiveMongoRepository<AdminArea, String> {


    Flux<AdminArea> findByLevel(AdminLevel level, Sort sort);   // find by admin level
    Flux<AdminArea> findByParentCode(String parentCode, Sort sort); // find by parent code
    Flux<AdminArea> findByLevelAndParentCode(AdminLevel level, String parentCode, Sort sort); // find by level and parent code
    Mono<Boolean> existsByParentCode(String parentCode);


}
