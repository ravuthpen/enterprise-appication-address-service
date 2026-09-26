package com.fund.server.addressservice.exception;


import com.fund.server.addressservice.domain.enumeration.Outcome;
import lombok.Getter;

@Getter
public class DuplicateAdminAreaException extends AdminAreaException {

    private final String code;
    public DuplicateAdminAreaException(String code){
        super(Outcome.DUPLICATE,"AdminArea already exists: "+code);
        this.code = code;
    }
}
