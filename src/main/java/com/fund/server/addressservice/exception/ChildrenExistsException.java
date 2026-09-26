package com.fund.server.addressservice.exception;

import com.fund.server.addressservice.domain.enumeration.Outcome;

public class ChildrenExistsException extends AddressException {
    public ChildrenExistsException(String code) {

        super(Outcome.VALIDATION,"Has Children: Can not delete AdminArea: "+code);

    }
}
