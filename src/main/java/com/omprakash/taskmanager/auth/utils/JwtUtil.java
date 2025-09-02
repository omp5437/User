package com.omprakash.taskmanager.auth.utils;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.Map;

@Component
public class JwtUtil {
    private static final String SECRET_KEY="bU7xA8qZ9Vy+Z5mXkJh/9O1NsZ2RyWLVqQ7dLjKk1ZY=";
    private static final SecretKey key = Keys.hmacShaKeyFor(SECRET_KEY.getBytes(StandardCharsets.UTF_8));

    public String generateToken(String username, Map<String, String> claims, long expiryMinutes){
        return Jwts.builder()
                .subject(username)
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis()+expiryMinutes*60*1000))
                .claims(claims)
                .signWith(key)
                .compact();
    }
    public String extractUserName(String token){
        return Jwts.parser()
                .verifyWith(key)
                .build()
                .parseSignedClaims(token)
                .getPayload()
                .getSubject();
    }

    public boolean validateToken(String username, String token){
        return username.equals(extractUserName(token)) && !isTokenExpired(token);
    }

    public boolean isTokenExpired(String token){
        return Jwts.parser()
                .verifyWith(key)
                .build()
                .parseSignedClaims(token)
                .getPayload()
                .getExpiration()
                .before(new Date());

    }

}
