package com.example.flight_booking_system.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import com.example.flight_booking_system.dto.flight.FlightRequest;
import com.example.flight_booking_system.dto.flight.FlightResponse;
import com.example.flight_booking_system.service.FlightService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/flights")
@CrossOrigin(origins = "*")
@Validated
public class FlightController {

    @Autowired
    private FlightService flightService;

    /**
     * Add Flight
     */
    @PostMapping
    public ResponseEntity<FlightResponse> addFlight(
            @Valid @RequestBody FlightRequest flightRequest) {

        FlightResponse response = flightService.addFlight(flightRequest);

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    /**
     * Get All Flights
     */
    @GetMapping
    public ResponseEntity<List<FlightResponse>> getAllFlights() {

        return ResponseEntity.ok(flightService.getAllFlights());
    }

    /**
     * Get Flight By ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<FlightResponse> getFlightById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                flightService.getFlightById(id));
    }

    /**
     * Update Flight
     */
    @PutMapping("/{id}")
    public ResponseEntity<FlightResponse> updateFlight(
            @PathVariable Long id,
            @Valid @RequestBody FlightRequest flightRequest) {

        return ResponseEntity.ok(
                flightService.updateFlight(id, flightRequest));
    }

    /**
     * Delete Flight
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteFlight(
            @PathVariable Long id) {

        flightService.deleteFlight(id);

        return ResponseEntity.ok("Flight deleted successfully.");
    }

}