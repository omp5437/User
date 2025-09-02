package com.omprakash.taskmanager.auth.service;

import com.omprakash.taskmanager.auth.dto.UserDto;
import com.omprakash.taskmanager.auth.payload.UserPayload;
import org.springframework.stereotype.Service;

import java.util.List;


public interface UserService {
    public UserDto addUser(UserPayload userPayload);
    public UserDto getUser(long id);
    public UserDto updateUser(long id,UserPayload userPayload);
    public String deleteUser(long id);
    public List<UserDto> getAllUsers();
}
