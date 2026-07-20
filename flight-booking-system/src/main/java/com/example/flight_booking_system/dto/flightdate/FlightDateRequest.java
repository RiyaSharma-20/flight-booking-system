package com.example.flight_booking_system.dto.flightdate;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDate;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

@Getter
@Setter
public class FlightDateRequest {

    @NotNull
    private Long flightId;

    @NotNull
    @FutureOrPresent
    private LocalDate journeyDate;

    @Min(1)
    private Double fare;

    @Min(0)
    private Integer availableSeats;

    private String status;

    public FlightDateRequest() {
    }

    // Generate Getters & Setters
}
