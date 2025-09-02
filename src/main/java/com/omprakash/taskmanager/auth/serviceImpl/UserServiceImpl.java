package com.omprakash.taskmanager.auth.serviceImpl;

import com.omprakash.taskmanager.auth.dto.UserDto;
import com.omprakash.taskmanager.auth.entity.User;
import com.omprakash.taskmanager.auth.exception.DuplicateResourceFoundException;
import com.omprakash.taskmanager.auth.exception.ResourceNotFoundException;
import com.omprakash.taskmanager.auth.payload.UserPayload;
import com.omprakash.taskmanager.auth.repository.UserRepository;
import com.omprakash.taskmanager.auth.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceImpl implements UserService {

   private  UserRepository userRepo;

    PasswordEncoder passwordEncoder;

    @Autowired
    public UserServiceImpl(UserRepository userRepo,PasswordEncoder passwordEncoder){
        this.userRepo=userRepo;
        this.passwordEncoder=passwordEncoder;
    }

    @Override
    public UserDto addUser(UserPayload userPayload) {
        if(userRepo.findUserByEmail(userPayload.getEmail())!=null)
            throw new DuplicateResourceFoundException("User","Email",userPayload.getEmail());

        if(userRepo.findUserByUsername(userPayload.getUsername())!=null)
            throw new DuplicateResourceFoundException("User","Username",userPayload.getUsername());
        User user=new User();
        user.setName(userPayload.getName());
        user.setUsername(userPayload.getUsername());
        user.setEmail(userPayload.getEmail());
        user.setPassword(passwordEncoder.encode(userPayload.getPassword()));
        User newUser=userRepo.save(user);
        return newUser.toDto();
    }

    @Override
    public UserDto getUser(long id) {
        User user=userRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("User","Id", String.valueOf(id)));//Exception handling pending
            return user.toDto();
    }

    @Override
    public UserDto updateUser(long id, UserPayload userPayload) {
        User user=userRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("User","Id",String.valueOf(id)));//Exception handling pending

            if(userPayload.getName()!=null){
                user.setName(userPayload.getName());
            }
            if(userPayload.getEmail()!=null){
                User existingUser=userRepo.findUserByEmail(userPayload.getEmail());
                if(existingUser!=null && existingUser.getId()!=id)
                  throw new DuplicateResourceFoundException("User","Email",userPayload.getEmail());
                user.setEmail(userPayload.getEmail());
            }
            if(userPayload.getPassword()!=null){
                user.setPassword(passwordEncoder.encode(userPayload.getPassword()));
            }

            User updatedUser=userRepo.save(user);
            return updatedUser.toDto();
    }

    @Override
    public String deleteUser(long id) {
        User user=userRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("User","Id",String.valueOf(id)));
            userRepo.deleteById(id);
            return "User Deleted successfully with Id: "+id;
    }

    @Override
    public List<UserDto> getAllUsers() {
        return userRepo.findAll().stream().map(User::toDto).toList();
    }
}
