package com.example.flight_booking_system.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.flight_booking_system.dto.search.FlightSearchRequest;
import com.example.flight_booking_system.dto.search.FlightSearchResponse;
import com.example.flight_booking_system.service.FlightSearchService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/search")
@CrossOrigin(origins = "*")
@Validated
public class FlightSearchController {

    @Autowired
    private FlightSearchService flightSearchService;

    @PostMapping("/flights")
    public ResponseEntity<List<FlightSearchResponse>> searchFlights(
            @Valid @RequestBody FlightSearchRequest request) {

        return ResponseEntity.ok(
                flightSearchService.searchFlights(request));

    }

}