package com.foodapplication.authservice.service;

import com.foodapplication.authservice.dto.AuthResponse;
import com.foodapplication.authservice.dto.LoginRequest;
import com.foodapplication.authservice.dto.RegisterRequest;

public interface Authservice {

    void register(RegisterRequest request);

    AuthResponse login(LoginRequest request);
}
