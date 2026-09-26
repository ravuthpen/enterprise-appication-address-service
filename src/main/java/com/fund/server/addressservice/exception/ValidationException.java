package com.fund.server.addressservice.exception;

import com.fund.server.addressservice.domain.enumeration.Outcome;

public class ValidationException extends AddressException {
    public ValidationException(String message) {
        super(Outcome.VALIDATION,message);
    }
}
