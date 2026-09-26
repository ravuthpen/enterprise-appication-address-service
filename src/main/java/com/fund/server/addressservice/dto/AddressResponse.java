package com.fund.server.addressservice.dto;


import com.fund.server.addressservice.domain.enumeration.AddressLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AddressResponse {
    private String code;

    private AddressLevel level;
    private String parentCode;
    private String nameKh;
    private String nameEn;
    private List<String> path;
    private Instant createAt;
    private Instant updateAt;
}
