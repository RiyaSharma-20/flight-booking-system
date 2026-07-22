package com.example.flight_booking_system.service.impl;
 
import java.util.List;
import java.util.stream.Collectors;
import com.example.flight_booking_system.exception.BadRequestException;
import com.example.flight_booking_system.enums.Role;
import org.springframework.stereotype.Service;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import com.example.flight_booking_system.dto.admin.AdminUserResponse;
import com.example.flight_booking_system.dto.admin.UpdateUserRoleRequest;
import com.example.flight_booking_system.entity.User;
import com.example.flight_booking_system.exception.ResourceNotFoundException;
import com.example.flight_booking_system.repository.UserRepository;
import com.example.flight_booking_system.service.AdminUserService;
 
@Service
public class AdminUserServiceImpl implements AdminUserService {
 
    private final UserRepository userRepository;
 
    public AdminUserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }
 
    @Override
    public List<AdminUserResponse> getAllUsers() {
 
        return userRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
 
    }
 
    @Override
    public AdminUserResponse getUserById(Long userId) {
 
        User user = userRepository.findById(userId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "User not found with ID : " + userId));
 
        return mapToResponse(user);
 
    }
 
    @Override
    public AdminUserResponse updateUserRole(
            Long userId,
            UpdateUserRoleRequest request) {
 
        User user = userRepository.findById(userId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "User not found with ID : " + userId));
 
        user.setRole(request.getRole());
 
        user = userRepository.save(user);
 
        return mapToResponse(user);
 
    }
 
    @Override
public AdminUserResponse disableUser(Long userId) {
 
    User user = userRepository.findById(userId)
            .orElseThrow(() ->
                    new ResourceNotFoundException(
                            "User not found with ID : " + userId));
 
    // Logged-in admin email
    Authentication authentication =
            SecurityContextHolder.getContext().getAuthentication();
 
    String loggedInEmail = authentication.getName();
  
    if (user.getEmail().equals(loggedInEmail)) {
    throw new BadRequestException(
            "You cannot change your own role.");
}
 
    // Prevent self-disable
    if (user.getEmail().equals(loggedInEmail)) {
        throw new BadRequestException(
                "You cannot disable your own account.");
    }
    
    if (user.getRole() == Role.ADMIN
        && userRepository.countByRole(Role.ADMIN) == 1) {
 
    throw new BadRequestException(
            "Cannot disable the last admin.");
}
    user.setEnabled(false);
 
    user = userRepository.save(user);
 
    return mapToResponse(user);
}
    @Override
    public AdminUserResponse enableUser(Long userId) {
    
        User user = userRepository.findById(userId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "User not found with ID : " + userId));
    
        user.setEnabled(true);
    
        user = userRepository.save(user);
    
        return mapToResponse(user);
    
    }
 
    // ================= Mapper =================
 
    private AdminUserResponse mapToResponse(User user) {
 
        AdminUserResponse response = new AdminUserResponse();
 
        response.setUserId(user.getId());
 
        response.setFirstName(user.getFirstName());
 
        response.setLastName(user.getLastName());
 
        response.setEmail(user.getEmail());
 
        response.setPhone(user.getPhone());
 
        response.setRole(user.getRole());
 
        response.setEnabled(user.getEnabled());
 
        return response;
 
    }
 
}
 