package com.example.flight_booking_system.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.flight_booking_system.dto.seatselection.SeatSelectionRequest;
import com.example.flight_booking_system.dto.seatselection.SeatSelectionResponse;
import com.example.flight_booking_system.service.SeatSelectionService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/seat-selection")
@CrossOrigin(origins = "*")
@Validated
public class SeatSelectionController {

    @Autowired
    private SeatSelectionService seatSelectionService;

    @PostMapping
    public ResponseEntity<SeatSelectionResponse> selectSeats(
            @Valid @RequestBody SeatSelectionRequest request) {

        return new ResponseEntity<>(
                seatSelectionService.selectSeats(request),
                HttpStatus.CREATED);
    }

    @GetMapping("/{flightDateId}")
    public ResponseEntity<List<String>> getBookedSeats(
            @PathVariable Long flightDateId) {

        return ResponseEntity.ok(
                seatSelectionService.getBookedSeats(flightDateId));
    }
}