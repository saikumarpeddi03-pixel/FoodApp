package com.foodapplication.authservice.secuirty;

import io.jsonwebtoken.Jwts;
import org.springframework.stereotype.Component;

import java.util.Date;
import java.util.UUID;

@Component
public class JWTUtility {

    private final String secrete = "secrete-key";

    public String generateToken(UUID userId, String role){
        return Jwts.builder()
                .setSubject(userId.toString())
                .claim("role",role)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis()+86400000))
                .compact();
    }
}
