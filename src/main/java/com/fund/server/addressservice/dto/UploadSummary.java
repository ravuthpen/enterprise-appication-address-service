package com.piseth.java.school.addressservice.dto;

import lombok.Data;

import java.util.List;

@Data
public class UploadSummary {
    private int totalRows;
    private int inserted;
    private int duplicated;
    private int validationError;
    private int parentMissing;
    private int otherErrors;

    private List<RowError> errors;

}


