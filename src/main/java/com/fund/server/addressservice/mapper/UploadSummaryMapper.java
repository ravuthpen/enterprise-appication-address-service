package com.piseth.java.school.addressservice.mapper;


import com.piseth.java.school.addressservice.dto.UploadSummary;
import com.piseth.java.school.addressservice.service.helper.ImportAccumulator;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UploadSummaryMapper {
    UploadSummary toUploadSummary(ImportAccumulator accumulator);
}
