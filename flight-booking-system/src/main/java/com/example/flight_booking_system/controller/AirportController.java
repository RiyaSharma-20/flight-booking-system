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

import com.example.flight_booking_system.dto.airport.AirportRequest;
import com.example.flight_booking_system.dto.airport.AirportResponse;
import com.example.flight_booking_system.service.AirportService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/airports")
@CrossOrigin(origins = "*")
@Validated
public class AirportController {

    @Autowired
    private AirportService airportService;

    @PostMapping
    public ResponseEntity<AirportResponse> addAirport(
            @Valid @RequestBody AirportRequest airportRequest) {

        AirportResponse response =
                airportService.addAirport(airportRequest);

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<AirportResponse>> getAllAirports() {

        return ResponseEntity.ok(airportService.getAllAirports());
    }

    @GetMapping("/{id}")
    public ResponseEntity<AirportResponse> getAirportById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                airportService.getAirportById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<AirportResponse> updateAirport(
            @PathVariable Long id,
            @Valid @RequestBody AirportRequest airportRequest) {

        return ResponseEntity.ok(
                airportService.updateAirport(id, airportRequest));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteAirport(
            @PathVariable Long id) {

        airportService.deleteAirport(id);

        return ResponseEntity.ok("Airport deleted successfully.");
    }

}
