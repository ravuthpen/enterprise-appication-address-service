package com.piseth.java.school.addressservice.domain;

import com.piseth.java.school.addressservice.domain.enumeration.AdminLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.*;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;
import java.util.List;

@Document("adminAreas")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AdminArea {

    @Id
    private String code;

    private AdminLevel level;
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
