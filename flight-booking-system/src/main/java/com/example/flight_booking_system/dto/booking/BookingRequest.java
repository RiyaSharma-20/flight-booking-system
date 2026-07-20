package com.example.flight_booking_system.dto.booking;

import java.util.List;

import com.example.flight_booking_system.dto.passenger.PassengerRequest;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class BookingRequest {

    @NotNull(message = "User Id is required")
    private Long userId;

    @NotNull(message = "Flight Date Id is required")
    private Long flightDateId;

    @Valid
    @NotEmpty(message = "At least one passenger is required")
    private List<PassengerRequest> passengers;

}