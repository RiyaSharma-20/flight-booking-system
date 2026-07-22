package com.example.flight_booking_system.service;
 
import java.util.List;
 
import com.example.flight_booking_system.dto.admin.AdminUserResponse;
import com.example.flight_booking_system.dto.admin.UpdateUserRoleRequest;
 
public interface AdminUserService {
 
    List<AdminUserResponse> getAllUsers();
 
    AdminUserResponse getUserById(Long userId);
 
    AdminUserResponse updateUserRole(
            Long userId,
            UpdateUserRoleRequest request);
 
    AdminUserResponse disableUser(Long userId);
 
    AdminUserResponse enableUser(Long userId);
 
}