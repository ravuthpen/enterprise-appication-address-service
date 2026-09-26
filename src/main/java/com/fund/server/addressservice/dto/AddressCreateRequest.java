package com.fund.server.addressservice.dto;


import com.fund.server.addressservice.domain.enumeration.AddressLevel;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AddressCreateRequest {

    @NotBlank
    @Pattern(regexp = "^\\d{2}(?:\\d{2}){0,3}$", message = "code must look like 12 or 12-03-07-02")
    private String code;

    @NotNull
    private AddressLevel level;
    private String parentCode;

    @NotBlank
    private String nameKh;
    @NotBlank
    private String nameEn;
}
