package com.example.flight_booking_system.dto.admin;
 
import com.example.flight_booking_system.enums.Role;
 
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
 
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AdminUserResponse {
 
    private Long userId;
 
    private String firstName;
 
    private String lastName;
 
    private String email;
 
    private String phone;
 
    private Role role;
 
    private Boolean enabled;
 
}