package com.piseth.java.school.addressservice.exception;

import com.piseth.java.school.addressservice.domain.enumeration.Outcome;

public class ChildrenExistsException extends AdminAreaException{
    public ChildrenExistsException(String code) {

        super(Outcome.VALIDATION,"Has Children: Can not delete AdminArea: "+code);

    }
}
