package com.omprakash.taskmanager.auth.payload;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class UserPayload {


    @NotBlank(message="Name is required")
    private String name;

    @NotBlank(message="Username cannot be blank")
    private String username;

    @NotBlank(message="Email is required")
    @Email(message="Please provide valid email")
    private String email;

    @NotBlank(message="Password cannot be blank")
    @Size(min=8,message = "Password should have minimum length of 8")
    private String password;
}
