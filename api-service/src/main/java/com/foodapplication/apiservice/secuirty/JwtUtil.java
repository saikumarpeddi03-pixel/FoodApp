package com.foodapplication.apiservice.secuirty;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

import javax.crypto.SecretKey;

public class JwtUtil {

    private static final String secrete ="mysecretkeymysecretkeymysecretkey";

    private static final SecretKey secreteKey = Keys.hmacShaKeyFor(secrete.getBytes());

    public static Claims validationToken(String token){
        return Jwts.parserBuilder()
                .setSigningKey(secreteKey)
                .build()
                .parseClaimsJws(token)
                .getBody();
    }
}
