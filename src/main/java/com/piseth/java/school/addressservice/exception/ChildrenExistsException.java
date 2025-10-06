package com.piseth.java.school.addressservice.exception;

public class ChildrenExistsException extends AdminAreaException{
    public ChildrenExistsException(String code) {
        super("Has Children: Can not delete AdminArea: "+code);
    }
}
