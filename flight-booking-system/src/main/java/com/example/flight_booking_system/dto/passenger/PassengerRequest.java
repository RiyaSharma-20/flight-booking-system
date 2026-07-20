package com.example.flight_booking_system.dto.passenger;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class PassengerRequest {

    @NotBlank(message = "First Name is required")
    private String firstName;

    @NotBlank(message = "Last Name is required")
    private String lastName;

    @Min(value = 1)
    @Max(value = 120)
    private Integer age;

    @NotBlank(message = "Gender is required")
    private String gender;

    @Email
    private String email;

    @Pattern(
            regexp = "^[6-9]\\d{9}$",
            message = "Invalid Mobile Number")
    private String phone;

    @NotBlank(message = "Seat Number is required")
    private String seatNumber;

}