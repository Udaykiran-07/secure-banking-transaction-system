package com.uday.securebankingsystem.service;

import com.uday.securebankingsystem.dto.request.LoginRequest;
import com.uday.securebankingsystem.dto.request.RegisterRequest;
import com.uday.securebankingsystem.dto.response.AuthResponse;

public interface AuthService {

    AuthResponse register(
            RegisterRequest request
    );

    AuthResponse login(
            LoginRequest request
    );
}