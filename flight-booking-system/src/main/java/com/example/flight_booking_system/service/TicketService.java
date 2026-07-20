package com.example.flight_booking_system.service;

import com.example.flight_booking_system.dto.ticket.TicketRequest;
import com.example.flight_booking_system.dto.ticket.TicketResponse;

public interface TicketService {

    TicketResponse generateTicket(TicketRequest request);

    TicketResponse getTicketByPnr(String pnr);

    TicketResponse getTicketByTicketNumber(String ticketNumber);

}