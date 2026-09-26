package com.fund.server.addressservice.dto;


import com.fund.server.addressservice.domain.enumeration.AddressLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AddressSlimResponse {
    private String code;
    private AddressLevel level;
    private String parentCode;
    private String nameEn;
}
