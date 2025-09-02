package com.omprakash.taskmanager.auth.controller;

import com.omprakash.taskmanager.auth.dto.JwtResponse;
import com.omprakash.taskmanager.auth.dto.RequestRefreshToken;
import com.omprakash.taskmanager.auth.dto.UserDto;
import com.omprakash.taskmanager.auth.entity.RefreshToken;
import com.omprakash.taskmanager.auth.entity.User;
import com.omprakash.taskmanager.auth.payload.LoginRequest;
import com.omprakash.taskmanager.auth.payload.UserPayload;
import com.omprakash.taskmanager.auth.repository.UserRepository;
import com.omprakash.taskmanager.auth.service.UserService;
import com.omprakash.taskmanager.auth.serviceImpl.RefreshTokenService;
import com.omprakash.taskmanager.auth.utils.JwtUtil;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping(value = "api/v1/users")
public class UserController {
    @Autowired
    UserService userService;

    @Autowired
    JwtUtil jwtUtil;

    @Autowired
    UserDetailsService userDetailsService;

    @Autowired
    RefreshTokenService refreshTokenservice;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private UserRepository userRepository;

    @PostMapping("/create")
    public ResponseEntity<?> addUser(
            @Valid @RequestBody UserPayload userPayload){

        UserDto newUser=userService.addUser(userPayload);
        return new ResponseEntity<>(newUser, HttpStatus.CREATED);
    }

    @PostMapping("/login")
    public ResponseEntity<JwtResponse> login(@RequestBody LoginRequest loginRequest){
        Authentication authentication=authenticationManager.authenticate
                (new UsernamePasswordAuthenticationToken(loginRequest.getUsername(),loginRequest.getPassword()));
         Map<String, String> claims=new HashMap<>();
        User user=userRepository.findUserByUsername(loginRequest.getUsername());
        claims.put("userId",String.valueOf(user.getId()));
        claims.put("userRole",user.getRole());
        String jwt=jwtUtil.generateToken(loginRequest.getUsername(),claims,60);
        String refreshToken=refreshTokenservice.generateRefreshToken(loginRequest.getUsername(),jwt);
        JwtResponse jwtResponse=new JwtResponse(jwt,refreshToken);
        return ResponseEntity.ok(jwtResponse);
    }

    @PostMapping("/refresh-token")
    public ResponseEntity<JwtResponse> refreshToken(@RequestBody RequestRefreshToken requestRefreshToken){
       RefreshToken refreshToken= refreshTokenservice.validateRefreshToken(requestRefreshToken.getRefreshToken());
        Map<String, String> claims=new HashMap<>();

        claims.put("userId",String.valueOf(refreshToken.getUser().getId()));
        claims.put("userRole",refreshToken.getUser().getRole());
        String jwt=jwtUtil.generateToken(refreshToken.getUser().getUsername(),claims,60);
       return ResponseEntity.ok(new JwtResponse(jwt,refreshToken.getToken()));

    }

    @GetMapping("/get/{id}")
    public ResponseEntity<UserDto> getUser(@PathVariable long id){
        UserDto user=userService.getUser(id);

        return new ResponseEntity<>(user,HttpStatus.OK);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<UserDto> updateUser(@PathVariable long id, @RequestBody UserPayload userPayload){
        UserDto updatedUser=userService.updateUser(id,userPayload);
        return new ResponseEntity<>(updatedUser,HttpStatus.OK);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable long id){
        String result=userService.deleteUser(id);
        if(result.equals("User not found")){
            return new ResponseEntity<>(result,HttpStatus.NOT_FOUND);
        }

        return new ResponseEntity<>(result,HttpStatus.OK);
    }

    @GetMapping("/get-all")
    public ResponseEntity<List<UserDto>> getAllUsers(){
        List<UserDto> userDtoList=userService.getAllUsers();
        return new ResponseEntity<>(userDtoList,HttpStatus.OK);
    }


}
