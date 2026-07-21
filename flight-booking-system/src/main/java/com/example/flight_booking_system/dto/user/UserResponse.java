package com.example.flight_booking_system.dto.user;
import com.example.flight_booking_system.enums.Role;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class UserResponse {

    private Long userId;

    private String firstName;

    private String lastName;

    private String email;

    private String phone;

    private Role role;

    private Boolean enabled;

}