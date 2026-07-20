package com.example.flight_booking_system.service;

import java.util.List;

import com.example.flight_booking_system.dto.user.UserRequest;
import com.example.flight_booking_system.dto.user.UserResponse;

public interface UserService {

    UserResponse createUser(UserRequest request);

    List<UserResponse> getAllUsers();

    UserResponse getUserById(Long id);

    UserResponse updateUser(Long id, UserRequest request);

    void deleteUser(Long id);

}