package com.piseth.java.school.addressservice.service.helper;

import com.piseth.java.school.addressservice.dto.RowError;
import com.piseth.java.school.addressservice.dto.RowResult;
import lombok.Getter;

import java.util.ArrayList;
import java.util.List;

@Getter
public class ImportAccumulator {
    private int totalRows;
    private int inserted;
    private int duplicated;
    private int validationError;
    private int parentMissing;
    private int otherErrors;

    private  List<RowError> errors = new ArrayList<>();

    public ImportAccumulator accumulate(final RowResult r){
        this.totalRows++;
        if(r.isInserted()){
            this.inserted++;
        }else {
            switch (r.getOutcome()){
                case DUPLICATE : this.duplicated++; break;
                case VALIDATION: this.validationError++; break;
                case PARENTING_MISSING: this.parentMissing++; break;
                case OTHER: this.otherErrors++; break;
            }
        }
        if(r.getError() != null){
            errors.add(r.getError());
        }
        return this;
    }
}
