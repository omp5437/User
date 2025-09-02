package com.omprakash.taskmanager.auth.serviceImpl;

import com.omprakash.taskmanager.auth.entity.RefreshToken;
import com.omprakash.taskmanager.auth.entity.User;
import com.omprakash.taskmanager.auth.exception.ResourceNotFoundException;
import com.omprakash.taskmanager.auth.repository.RefreshTokenRepository;
import com.omprakash.taskmanager.auth.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.UUID;


@Service
public class RefreshTokenService {

    @Autowired
    RefreshTokenRepository refreshTokenRepo;

    @Autowired
    UserRepository userRepository;

    private final long validityOfRefreshToken=5*60*1000;

    public RefreshToken validateRefreshToken(String token){

        RefreshToken refreshToken= refreshTokenRepo.findByToken(token);
        if(refreshToken==null){
            throw  new ResourceNotFoundException("RefreshToken","token",token);
        }

        if(refreshToken.getExpiryTime().isBefore(Instant.now())){
            refreshTokenRepo.deleteById(refreshToken.getId());
            throw new RuntimeException("Refresh token is expired, please have a sign-in request");
        }
        return refreshToken;
    }

    public String generateRefreshToken(String username,String jwtToken){

        User user = userRepository.findUserByUsername(username);

        if(user==null){
            throw new ResourceNotFoundException("User","username",username);
        }

        RefreshToken refreshToken=refreshTokenRepo.findByUser(user);
        if(refreshToken!=null)
         refreshTokenRepo.deleteById(refreshToken.getId());

        RefreshToken newRefreshToken= new RefreshToken();
                   newRefreshToken.setToken(String.valueOf(UUID.randomUUID()));
                   newRefreshToken.setUser(user);
                   newRefreshToken.setExpiryTime(Instant.now().plusMillis(validityOfRefreshToken));

        RefreshToken newRefreshToken1=refreshTokenRepo.save(newRefreshToken);
        return newRefreshToken1.getToken();
    }




}
