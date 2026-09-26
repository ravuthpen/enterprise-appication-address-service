package com.fund.server.addressservice.exception;

import com.fund.server.addressservice.domain.enumeration.Outcome;

public class AdminAreaNotFoundException extends AdminAreaException{
    public AdminAreaNotFoundException(String code) {
        super(Outcome.OTHER, "AdminArea not found: " + code);
    }
}
