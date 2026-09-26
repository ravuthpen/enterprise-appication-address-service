package com.fund.server.addressservice.exception;

import com.fund.server.addressservice.domain.enumeration.Outcome;

public class AddressNotFoundException extends AddressException {
    public AddressNotFoundException(String code) {
        super(Outcome.OTHER, "AdminArea not found: " + code);
    }
}
