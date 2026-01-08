package com.piseth.java.school.addressservice.mapper;


import com.piseth.java.school.addressservice.domain.AdminArea;
import com.piseth.java.school.addressservice.dto.AdminAreaCreateRequest;
import com.piseth.java.school.addressservice.dto.AdminAreaResponse;
import com.piseth.java.school.addressservice.dto.AdminAreaSlimResponse;
import com.piseth.java.school.addressservice.dto.AdminAreaUpdateRequest;
import org.mapstruct.*;

import java.util.ArrayList;
import java.util.List;

@Mapper(componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.IGNORE,
        nullValueCheckStrategy = NullValueCheckStrategy.ALWAYS,
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE

)
public interface AdminAreaMapper {

    @Mapping(target = "path", expression = "java(buildPath(dto.getCode()))")
//    @Mapping(target = "createAt", ignore = true)
//    @Mapping(target = "updateAt", ignore = true)
//    @Mapping(target = "version", ignore = true)
    AdminArea toEntity(AdminAreaCreateRequest dto);
    /*
    12 -> [12]
    1201 -> [12, 1201]
    120101 -> [12, 1201, 120101]
    12010101 -> [12, 1201, 120101, 12010101]
    * */

    default List<String> buildPath(String code){

        if(code == null || code.isBlank()){
            return List.of();
        }

        final String trimmed = code.trim();
        final int len = trimmed.length();

        if((len%2 != 0) || len >8){
            return List.of(trimmed);
        }
        List<String> path = new ArrayList<>(len /2);
        for (int i=2; i<=len;i+=2){
            path.add(trimmed.substring(0, i));

        }
        return path;

        /*
        String[] paths = code.split("-");
        List<String> path = new ArrayList<>(paths.length);
        String acc = "";
        for(int i = 0; i< paths.length; i++){
            if(i == 0){
                acc = paths[i];
            }else {
                acc = acc + "-" + paths[1];
            }
            path.add(acc);
        }
        **/


    }

    // mapper entity to dto
    AdminAreaResponse toResponse(AdminArea entity);
    AdminAreaSlimResponse toSlimResponse(AdminArea entity);

    //    @Mapping(target = "path", ignore = true)
    //    @Mapping(target = "createAt", ignore = true)
    //    @Mapping(target = "updateAt", ignore = true)
    //    @Mapping(target = "version", ignore = true)
    //    @Mapping(target = "level", ignore = true)
    //    @Mapping(target = "code", ignore = true)
    //    @Mapping(target = "parentCode", ignore = true)
    void update(@MappingTarget  AdminArea target, AdminAreaUpdateRequest dto);
}
 