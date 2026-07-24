package com.example.flight_booking_system.controller;
 
import java.util.List;
 
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
 
import com.example.flight_booking_system.dto.admin.AdminUserResponse;
import com.example.flight_booking_system.dto.admin.UpdateUserRoleRequest;
import com.example.flight_booking_system.service.AdminUserService;
 
import jakarta.validation.Valid;
 
@RestController
@RequestMapping("/api/admin/users")
@CrossOrigin(origins = "*")
@Validated
public class AdminUserController {
 
    private final AdminUserService adminUserService;
 
    public AdminUserController(AdminUserService adminUserService) {
        this.adminUserService = adminUserService;
    }
 
    /**
     * Get All Users
     */
    @GetMapping
    public ResponseEntity<List<AdminUserResponse>> getAllUsers() {
 
        return ResponseEntity.ok(adminUserService.getAllUsers());
 
    }
 
    /**
     * Get User By ID
     */
    @GetMapping("/{userId}")
    public ResponseEntity<AdminUserResponse> getUserById(
            @PathVariable Long userId) {
 
        return ResponseEntity.ok(
                adminUserService.getUserById(userId));
 
    }
 
    /**
     * Update User Role
     */
    @PutMapping("/{userId}/role")
    public ResponseEntity<AdminUserResponse> updateUserRole(
            @PathVariable Long userId,
            @Valid @RequestBody UpdateUserRoleRequest request) {
 
        return ResponseEntity.ok(
                adminUserService.updateUserRole(userId, request));
 
    }
 
    /**
     * Delete User
     */
    @PutMapping("/{userId}/disable")
    public ResponseEntity<AdminUserResponse> disableUser(
            @PathVariable Long userId) {
    
        return ResponseEntity.ok(
                adminUserService.disableUser(userId));
    
    }
    @PutMapping("/{userId}/enable")
    public ResponseEntity<AdminUserResponse> enableUser(
            @PathVariable Long userId) {
    
        return ResponseEntity.ok(
                adminUserService.enableUser(userId));
    
    }
 
}
 