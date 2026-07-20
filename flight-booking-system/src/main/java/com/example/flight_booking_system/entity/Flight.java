package com.example.flight_booking_system.entity;

import java.time.LocalTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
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
@Table(name = "flights")
public class Flight {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long flightId;

    @NotBlank(message = "Airline name is required")
    @Column(nullable = false)
    private String airlineName;

    @NotBlank(message = "Flight number is required")
    @Column(nullable = false, unique = true)
    private String flightNumber;

    @ManyToOne
    @JoinColumn(name = "source_airport_id", nullable = false)
    private Airport sourceAirport;

    @ManyToOne
    @JoinColumn(name = "destination_airport_id", nullable = false)
    private Airport destinationAirport;

    @NotNull(message = "Departure time is required")
    private LocalTime departureTime;

    @NotNull(message = "Arrival time is required")
    private LocalTime arrivalTime;

    @NotBlank(message = "Duration is required")
    private String duration;

    // @Min(value = 1, message = "Price must be greater than 0")
    // private Double price;

    @Min(value = 1, message = "Total seats must be greater than 0")
    private Integer totalSeats;

    // @Min(value = 0, message = "Available seats cannot be negative")
    // private Integer availableSeats;

    // @NotBlank(message = "Flight status is required")
    // private String flightStatus;

    public Flight() {
    }

    // Generate Constructor, Getters and Setters using your IDE
}
