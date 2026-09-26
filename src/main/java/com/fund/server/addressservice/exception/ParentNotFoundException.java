package com.fund.server.addressservice.exception;

import com.fund.server.addressservice.domain.enumeration.Outcome;

public class ParentNotFoundException extends AddressException {
    public ParentNotFoundException( final String parentCode) {
        super(Outcome.PARENTING_MISSING,"Parent not found: "+parentCode);
    }
}
