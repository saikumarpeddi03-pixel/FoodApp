package com.foodapplication.authservice.service.impl;

import com.foodapplication.authservice.dto.AuthResponse;
import com.foodapplication.authservice.dto.LoginRequest;
import com.foodapplication.authservice.dto.RegisterRequest;
import com.foodapplication.authservice.entity.User;
import com.foodapplication.authservice.repository.UserRepository;
import com.foodapplication.authservice.secuirty.JWTUtility;
import com.foodapplication.authservice.service.Authservice;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthServiceImpl implements Authservice {

    private final UserRepository userRepository;

    private final PasswordEncoder passwordEncoder;
    private final JWTUtility jwtUtility;

    public AuthServiceImpl(UserRepository userRepository, PasswordEncoder passwordEncoder, JWTUtility jwtUtility) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtility = jwtUtility;
    }

    @Override
    public void register(RegisterRequest request) {
        if(userRepository.existsByEmail(request.getEmail())){
            throw new RuntimeException("Email already Exist");
        }
        User user = new User();
        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());
        user.setEmail(request.getEmail());
        user.setPassword(request.getPassword());
        user.setRole("User");
        userRepository.save(user);


    }

    @Override
    public AuthResponse login(LoginRequest request) {
        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found"));

        if(passwordEncoder.matches(request.getPassword(), user.getPassword())){
            throw new RuntimeException("Invalid Password");
        }

        String token = jwtUtility.generateToken(user.getId(), user.getRole());
        return new AuthResponse(token);
    }
}
