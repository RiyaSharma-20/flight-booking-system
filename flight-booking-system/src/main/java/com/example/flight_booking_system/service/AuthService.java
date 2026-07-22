package com.example.flight_booking_system.service;
 
import com.example.flight_booking_system.dto.auth.LoginRequest;
import com.example.flight_booking_system.dto.auth.LoginResponse;
import com.example.flight_booking_system.dto.auth.RegisterRequest;
 
public interface AuthService {
 
    LoginResponse register(RegisterRequest request);
 
    LoginResponse login(LoginRequest request);
 
}