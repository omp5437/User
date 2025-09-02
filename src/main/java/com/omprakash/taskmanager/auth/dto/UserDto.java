package com.omprakash.taskmanager.auth.dto;

import lombok.Data;

@Data
public class UserDto {
    private String name;
    private String email;
    private String username;

    public UserDto(String name, String email, String username) {
        this.name=name;
        this.email=email;
        this.username=username;
    }
}
