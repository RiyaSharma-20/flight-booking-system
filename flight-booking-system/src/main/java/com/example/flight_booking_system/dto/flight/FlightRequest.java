package com.example.flight_booking_system.dto.flight;

import java.time.LocalTime;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class FlightRequest {

    @NotBlank
    private String airlineName;

    @NotBlank
    private String flightNumber;

    @NotNull
    private Long sourceAirportId;

    @NotNull
    private Long destinationAirportId;

    @NotNull
    private LocalTime departureTime;

    @NotNull
    private LocalTime arrivalTime;

    @NotBlank
    private String duration;

    // @Min(1)
    // private Double price;

    @Min(1)
    private Integer totalSeats;

    // @Min(0)
    // private Integer availableSeats;

    // @NotBlank
    // private String flightStatus;

    // public FlightRequest() {
    // }

    // Generate Getters and Setters
}