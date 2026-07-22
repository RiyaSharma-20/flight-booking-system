package com.example.flight_booking_system.service.impl;
 
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
 
import com.example.flight_booking_system.dto.auth.LoginRequest;
import com.example.flight_booking_system.dto.auth.LoginResponse;
import com.example.flight_booking_system.dto.auth.RegisterRequest;
import com.example.flight_booking_system.entity.User;
import com.example.flight_booking_system.enums.Role;
import com.example.flight_booking_system.exception.BadRequestException;
import com.example.flight_booking_system.repository.UserRepository;
import com.example.flight_booking_system.security.JwtUtil;
import com.example.flight_booking_system.service.AuthService;
 
@Service
public class AuthServiceImpl implements AuthService {
 
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;
 
    public AuthServiceImpl(UserRepository userRepository,
                           PasswordEncoder passwordEncoder,
                           AuthenticationManager authenticationManager,
                           JwtUtil jwtUtil) {
 
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
        this.jwtUtil = jwtUtil;
    }
 
    @Override
    public LoginResponse register(RegisterRequest request) {
 
        if (userRepository.findByEmail(request.getEmail()).isPresent()) {
            throw new BadRequestException("Email already exists.");
        }
 
        User user = new User();
 
        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());
        user.setEmail(request.getEmail());
 
        // Encrypt Password
        user.setPassword(passwordEncoder.encode(request.getPassword()));
 
        user.setPhone(request.getPhone());
 
        user.setRole(Role.USER);
 
        user.setEnabled(true);
 
        user = userRepository.save(user);
 
        String token = jwtUtil.generateToken(user.getEmail());
 
        return buildResponse(user, token, "Registration Successful");
 
    }
 
    @Override
    public LoginResponse login(LoginRequest request) {
 
        authenticationManager.authenticate(
 
                new UsernamePasswordAuthenticationToken(
                        request.getEmail(),
                        request.getPassword())
 
        );
 
        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() ->
                        new BadRequestException("Invalid Email or Password"));
 
        String token = jwtUtil.generateToken(user.getEmail());
 
        return buildResponse(user, token, "Login Successful");
 
    }
 
    // ================= Helper Method =================
 
    private LoginResponse buildResponse(User user,
                                        String token,
                                        String message) {
 
        LoginResponse response = new LoginResponse();
 
        response.setToken(token);
 
        response.setUserId(user.getId());
 
        response.setFirstName(user.getFirstName());
 
        response.setLastName(user.getLastName());
 
        response.setEmail(user.getEmail());
 
        response.setRole(user.getRole().name());
 
        response.setMessage(message);
 
        return response;
 
    }
 
}