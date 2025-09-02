package com.omprakash.taskmanager.auth.exception;

import lombok.Data;

@Data
public class ResourceNotFoundException extends RuntimeException{
    private String resource;
    private String field;
    private String value;
    public ResourceNotFoundException(String resource,String field,String value) {
        this.resource = resource;
        this.field = field;
        this.value = value;
    }

}
