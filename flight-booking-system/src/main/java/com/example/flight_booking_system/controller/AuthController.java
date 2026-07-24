package com.example.flight_booking_system.controller;
 
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
 
import com.example.flight_booking_system.dto.auth.LoginRequest;
import com.example.flight_booking_system.dto.auth.LoginResponse;
import com.example.flight_booking_system.dto.auth.RegisterRequest;
import com.example.flight_booking_system.service.AuthService;
 
import jakarta.validation.Valid;
 
@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
@Validated
public class AuthController {
 
    private final AuthService authService;
 
    public AuthController(AuthService authService) {
        this.authService = authService;
    }
 
    /**
     * Register User
     */
    @PostMapping("/register")
    public ResponseEntity<LoginResponse> register(
            @Valid @RequestBody RegisterRequest request) {
 
        return new ResponseEntity<>(
                authService.register(request),
                HttpStatus.CREATED);
 
    }
 
    /**
     * Login User
     */
    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(
            @Valid @RequestBody LoginRequest request) {
 
        return ResponseEntity.ok(
                authService.login(request));
 
    }
 
}