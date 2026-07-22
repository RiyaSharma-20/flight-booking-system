package com.example.flight_booking_system.dto.admin;
 
import com.example.flight_booking_system.enums.Role;
 
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
 
@Getter
@Setter
public class UpdateUserRoleRequest {
 
    @NotNull(message = "Role is required")
    private Role role;

 
}