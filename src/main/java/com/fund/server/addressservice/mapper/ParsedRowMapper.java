package com.fund.server.addressservice.mapper;

import com.fund.server.addressservice.dto.AddressCreateRequest;
import com.fund.server.addressservice.dto.ParsedRow;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ParsedRowMapper {

    AddressCreateRequest toCreateRequest(ParsedRow row);
}
