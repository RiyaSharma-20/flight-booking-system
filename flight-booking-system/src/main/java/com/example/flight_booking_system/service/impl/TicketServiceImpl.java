package com.example.flight_booking_system.service.impl;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.flight_booking_system.dto.ticket.TicketRequest;
import com.example.flight_booking_system.dto.ticket.TicketResponse;
import com.example.flight_booking_system.entity.Booking;
import com.example.flight_booking_system.entity.Passenger;
import com.example.flight_booking_system.entity.Ticket;
import com.example.flight_booking_system.enums.TicketStatus;
import com.example.flight_booking_system.exception.BadRequestException;
import com.example.flight_booking_system.exception.ResourceNotFoundException;
import com.example.flight_booking_system.repository.BookingRepository;
import com.example.flight_booking_system.repository.PassengerRepository;
import com.example.flight_booking_system.repository.TicketRepository;
import com.example.flight_booking_system.service.TicketService;

@Service
public class TicketServiceImpl implements TicketService {

    @Autowired
    private TicketRepository ticketRepository;

    @Autowired
    private BookingRepository bookingRepository;

    @Autowired
    private PassengerRepository passengerRepository;

    @Override
    public TicketResponse generateTicket(TicketRequest request) {

        Booking booking = bookingRepository.findById(request.getBookingId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Booking not found"));

        Ticket existingTicket = ticketRepository
        .findByBookingBookingId(booking.getBookingId())
        .orElse(null);

if (existingTicket != null) {
    return mapToResponse(existingTicket);
}

        Ticket ticket = new Ticket();

        ticket.setBooking(booking);
        ticket.setPnr(generatePNR());
        ticket.setTicketNumber(generateTicketNumber());
        ticket.setTicketStatus(TicketStatus.ISSUED);

        ticket = ticketRepository.save(ticket);

        return mapToResponse(ticket);
    }

    @Override
    public TicketResponse getTicketByPnr(String pnr) {

        Ticket ticket = ticketRepository.findByPnr(pnr)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Ticket not found"));

        return mapToResponse(ticket);
    }

    @Override
    public TicketResponse getTicketByTicketNumber(String ticketNumber) {

        Ticket ticket = ticketRepository.findByTicketNumber(ticketNumber)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Ticket not found"));

        return mapToResponse(ticket);
    }

    // ================= Helper Methods =================

    private String generatePNR() {

        Random random = new Random();

        String pnr;

        do {
            pnr = "PNR" + (100000 + random.nextInt(900000));
        }
        while (ticketRepository.existsByPnr(pnr));

        return pnr;
    }

    private String generateTicketNumber() {

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("yyyyMMddHHmmss");

        return "TKT" + LocalDateTime.now().format(formatter);
    }

    private TicketResponse mapToResponse(Ticket ticket) {

        Booking booking = ticket.getBooking();

        List<Passenger> passengers =
                passengerRepository.findByBookingBookingId(
                        booking.getBookingId());

        TicketResponse response = new TicketResponse();

        response.setTicketId(ticket.getTicketId());

        response.setTicketNumber(ticket.getTicketNumber());

        response.setPnr(ticket.getPnr());

        response.setBookingReference(
                booking.getBookingReference());

        response.setAirlineName(
                booking.getFlightDate()
                        .getFlight()
                        .getAirlineName());

        response.setFlightNumber(
                booking.getFlightDate()
                        .getFlight()
                        .getFlightNumber());

        response.setSourceAirport(
                booking.getFlightDate()
                        .getFlight()
                        .getSourceAirport()
                        .getCity()
                + " ("
                + booking.getFlightDate()
                        .getFlight()
                        .getSourceAirport()
                        .getAirportCode()
                + ")");

        response.setDestinationAirport(
                booking.getFlightDate()
                        .getFlight()
                        .getDestinationAirport()
                        .getCity()
                + " ("
                + booking.getFlightDate()
                        .getFlight()
                        .getDestinationAirport()
                        .getAirportCode()
                + ")");

        response.setJourneyDate(
                booking.getFlightDate().getJourneyDate());

        response.setIssueDate(
                ticket.getIssueDate());

        response.setTotalFare(
                booking.getTotalFare());

        response.setTicketStatus(
                ticket.getTicketStatus().name());

        List<String> passengerNames = new ArrayList<>();
        List<String> seatNumbers = new ArrayList<>();

        for (Passenger passenger : passengers) {

            passengerNames.add(
                    passenger.getFirstName() + " "
                            + passenger.getLastName());

            seatNumbers.add(
                    passenger.getSeatNumber());
        }

        response.setPassengerNames(passengerNames);

        response.setSeatNumbers(seatNumbers);

        return response;
    }

}