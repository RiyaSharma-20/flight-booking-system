package com.example.flight_booking_system.service.impl;

import org.springframework.stereotype.Service;

import com.example.flight_booking_system.dto.auth.AuthResponse;
import com.example.flight_booking_system.dto.auth.LoginRequest;
import com.example.flight_booking_system.dto.auth.RegisterRequest;
import com.example.flight_booking_system.service.AuthService;

@Service
public class AuthServiceImpl implements  AuthService {

    @Override
    public AuthResponse registerUser(RegisterRequest registerRequest) {

        return null;
    }

    @Override
    public AuthResponse loginUser(LoginRequest loginRequest) {

        return null;
    }

}
