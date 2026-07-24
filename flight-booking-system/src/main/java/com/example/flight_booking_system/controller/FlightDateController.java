package com.example.flight_booking_system.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.flight_booking_system.dto.flightdate.FlightDateRequest;
import com.example.flight_booking_system.dto.flightdate.FlightDateResponse;
import com.example.flight_booking_system.service.FlightDateService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/flight-dates")
@CrossOrigin(origins = "*")
@Validated
public class FlightDateController {

    @Autowired
    private FlightDateService flightDateService;

    /**
     * Add Flight Date
     */
    @PostMapping
    public ResponseEntity<FlightDateResponse> addFlightDate(
            @Valid @RequestBody FlightDateRequest request) {

        FlightDateResponse response =
                flightDateService.addFlightDate(request);

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    /**
     * Get All Flight Dates
     */
    @GetMapping
    public ResponseEntity<List<FlightDateResponse>> getAllFlightDates() {

        return ResponseEntity.ok(
                flightDateService.getAllFlightDates());
    }

    /**
     * Get Flight Date By Id
     */
    @GetMapping("/{id}")
    public ResponseEntity<FlightDateResponse> getFlightDateById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                flightDateService.getFlightDateById(id));
    }

    /**
     * Update Flight Date
     */
    @PutMapping("/{id}")
    public ResponseEntity<FlightDateResponse> updateFlightDate(
            @PathVariable Long id,
            @Valid @RequestBody FlightDateRequest request) {

        return ResponseEntity.ok(
                flightDateService.updateFlightDate(id, request));
    }

    /**
     * Delete Flight Date
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteFlightDate(
            @PathVariable Long id) {

        flightDateService.deleteFlightDate(id);

        return ResponseEntity.ok(
                "Flight Date deleted successfully.");
    }

}