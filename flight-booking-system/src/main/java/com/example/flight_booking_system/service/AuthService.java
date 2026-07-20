package com.example.flight_booking_system.service;

import com.example.flight_booking_system.dto.auth.AuthResponse;
import com.example.flight_booking_system.dto.auth.LoginRequest;
import com.example.flight_booking_system.dto.auth.RegisterRequest;

public interface AuthService {

    AuthResponse registerUser(RegisterRequest registerRequest);

    AuthResponse loginUser(LoginRequest loginRequest);

}
