package com.uday.securebankingsystem.service.impl;

import com.uday.securebankingsystem.dto.request.LoginRequest;
import com.uday.securebankingsystem.dto.request.RegisterRequest;
import com.uday.securebankingsystem.dto.response.AuthResponse;
import com.uday.securebankingsystem.entity.User;
import com.uday.securebankingsystem.repository.UserRepository;
import com.uday.securebankingsystem.security.JwtService;
import com.uday.securebankingsystem.service.AuthService;

import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl
        implements AuthService {

    private final UserRepository userRepository;

    private final PasswordEncoder passwordEncoder;

    private final JwtService jwtService;

    @Override
    public AuthResponse register(
            RegisterRequest request) {

        if(userRepository.existsByEmail(
                request.getEmail())) {

            throw new RuntimeException(
                    "Email already exists"
            );
        }

        User user =
                User.builder()
                        .name(request.getName())
                        .email(request.getEmail())
                        .password(
                                passwordEncoder.encode(
                                        request.getPassword()
                                )
                        )
                        .build();

        userRepository.save(user);

        String token =
                jwtService.generateToken(
                        org.springframework.security.core.userdetails.User
                                .builder()
                                .username(user.getEmail())
                                .password(user.getPassword())
                                .authorities("USER")
                                .build()
                );

        return AuthResponse.builder()
                .token(token)
                .message(
                        "User Registered Successfully"
                )
                .build();
    }

    @Override
    public AuthResponse login(
            LoginRequest request) {

        User user =
                userRepository.findByEmail(
                                request.getEmail())
                        .orElseThrow(
                                () -> new RuntimeException(
                                        "User not found"
                                ));

        if(!passwordEncoder.matches(
                request.getPassword(),
                user.getPassword()
        )) {

            throw new RuntimeException(
                    "Invalid password"
            );
        }

        String token =
                jwtService.generateToken(
                        org.springframework.security.core.userdetails.User
                                .builder()
                                .username(user.getEmail())
                                .password(user.getPassword())
                                .authorities("USER")
                                .build()
                );

        return AuthResponse.builder()
                .token(token)
                .message("Login Success")
                .build();
    }
}