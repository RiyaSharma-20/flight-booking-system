package com.example.flight_booking_system.controller;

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

import com.example.flight_booking_system.dto.ticket.TicketRequest;
import com.example.flight_booking_system.dto.ticket.TicketResponse;
import com.example.flight_booking_system.service.TicketService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/tickets")
@CrossOrigin(origins = "*")
@Validated
public class TicketController {

    @Autowired
    private TicketService ticketService;

    @PostMapping
    public ResponseEntity<TicketResponse> generateTicket(
            @Valid @RequestBody TicketRequest request) {

        return new ResponseEntity<>(
                ticketService.generateTicket(request),
                HttpStatus.CREATED);
    }

    @GetMapping("/pnr/{pnr}")
    public ResponseEntity<TicketResponse> getTicketByPnr(
            @PathVariable String pnr) {

        return ResponseEntity.ok(
                ticketService.getTicketByPnr(pnr));
    }

    @GetMapping("/ticket-number/{ticketNumber}")
    public ResponseEntity<TicketResponse> getTicketByTicketNumber(
            @PathVariable String ticketNumber) {

        return ResponseEntity.ok(
                ticketService.getTicketByTicketNumber(ticketNumber));
    }

}