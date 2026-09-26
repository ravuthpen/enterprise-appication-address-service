package com.fund.server.addressservice.exception;


import com.fund.server.addressservice.domain.enumeration.Outcome;
import lombok.Getter;

@Getter
public class DuplicateAddressException extends AddressException {

    private final String code;
    public DuplicateAddressException(String code){
        super(Outcome.DUPLICATE,"AdminArea already exists: "+code);
        this.code = code;
    }
}
