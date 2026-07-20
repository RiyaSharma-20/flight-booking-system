package com.example.flight_booking_system.entity;

import java.time.LocalDate;

import jakarta.persistence.*;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@Entity
@Table(name = "flight_dates")
public class FlightDate {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long flightDateId;

    @ManyToOne
    @JoinColumn(name = "flight_id", nullable = false)
    private Flight flight;

    @NotNull(message = "Journey Date is required")
    @FutureOrPresent(message = "Journey Date cannot be in the past")
    private LocalDate journeyDate;

    @Min(value = 1, message = "Fare must be greater than zero")
    private Double fare;

    @Min(value = 0, message = "Available Seats cannot be negative")
    private Integer availableSeats;

    @NotBlank(message = "Status is required")
    private String status;

    public FlightDate() {
    }

    // Generate Constructor
    // Generate Getters & Setters
}