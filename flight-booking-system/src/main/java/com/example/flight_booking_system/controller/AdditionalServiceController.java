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
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.flight_booking_system.dto.additionalservice.AdditionalServiceRequest;
import com.example.flight_booking_system.dto.additionalservice.AdditionalServiceResponse;
import com.example.flight_booking_system.service.AdditionalServiceService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/additional-services")
@CrossOrigin(origins = "*")
@Validated
public class AdditionalServiceController {

    @Autowired
    private AdditionalServiceService additionalServiceService;

    // Add Additional Service
    @PostMapping
    public ResponseEntity<AdditionalServiceResponse> addService(
            @Valid @RequestBody AdditionalServiceRequest request) {

        return new ResponseEntity<>(
                additionalServiceService.addService(request),
                HttpStatus.CREATED);
    }

    // Get All Services of a Booking
    @GetMapping("/booking/{bookingId}")
    public ResponseEntity<List<AdditionalServiceResponse>> getServicesByBooking(
            @PathVariable Long bookingId) {

        return ResponseEntity.ok(
                additionalServiceService.getServicesByBooking(bookingId));
    }

    // Delete Additional Service
    @DeleteMapping("/{serviceId}")
    public ResponseEntity<String> deleteService(
            @PathVariable Long serviceId) {

        additionalServiceService.deleteService(serviceId);

        return ResponseEntity.ok("Additional Service deleted successfully.");
    }

}