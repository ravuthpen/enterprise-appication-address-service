package com.piseth.java.school.addressservice.mapper;

import com.piseth.java.school.addressservice.dto.AdminAreaCreateRequest;
import com.piseth.java.school.addressservice.dto.ParsedRow;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ParsedRowMapper {

    AdminAreaCreateRequest toCreateRequest(ParsedRow row);
}
