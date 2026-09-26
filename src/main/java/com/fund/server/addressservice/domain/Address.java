package com.fund.server.addressservice.domain;

import com.fund.server.addressservice.domain.enumeration.AddressLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.*;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;
import java.util.List;

@Document("common-address")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Address {

    @Id
    private String code;

    private AddressLevel level;
    private String parentCode;
    private String nameKh;
    private String nameEn;
    private List<String> path;

    @CreatedDate
    private Instant createAt;
    @LastModifiedDate
    private Instant updateAt;

    @Version
    private Long version;
}
