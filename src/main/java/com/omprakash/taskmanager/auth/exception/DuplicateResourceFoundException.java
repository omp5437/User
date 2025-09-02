package com.omprakash.taskmanager.auth.exception;

import lombok.Data;

@Data
public class DuplicateResourceFoundException extends RuntimeException{
    private String resource;
    private String field;
    private String value;
    public DuplicateResourceFoundException(String resource,String field,String value) {
        this.resource = resource;
        this.field = field;
        this.value = value;
    }
}
