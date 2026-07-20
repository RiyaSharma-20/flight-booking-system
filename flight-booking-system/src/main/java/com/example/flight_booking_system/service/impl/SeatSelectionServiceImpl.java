package com.example.flight_booking_system.service.impl;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.flight_booking_system.dto.seatselection.SeatSelectionRequest;
import com.example.flight_booking_system.dto.seatselection.SeatSelectionResponse;
import com.example.flight_booking_system.entity.FlightDate;
import com.example.flight_booking_system.entity.SeatSelection;
import com.example.flight_booking_system.exception.BadRequestException;
import com.example.flight_booking_system.exception.ResourceNotFoundException;
import com.example.flight_booking_system.repository.FlightDateRepository;
import com.example.flight_booking_system.repository.SeatSelectionRepository;
import com.example.flight_booking_system.service.SeatSelectionService;

@Service
public class SeatSelectionServiceImpl implements SeatSelectionService {

    @Autowired
    private SeatSelectionRepository seatSelectionRepository;

    @Autowired
    private FlightDateRepository flightDateRepository;

    @Override
    @Transactional
    public SeatSelectionResponse selectSeats(SeatSelectionRequest request) {

        FlightDate flightDate = flightDateRepository.findById(request.getFlightDateId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Flight Date not found."));
        

        if (request.getSeatNumbers().size() > flightDate.getAvailableSeats()) {

            throw new BadRequestException(
                    "Requested seats exceed available seats.");
        }
        // Validate all seats first
        for (String seat : request.getSeatNumbers()) {

            if (seatSelectionRepository.existsByFlightDateFlightDateIdAndSeatNumber(
                    request.getFlightDateId(),
                    seat)) {

                throw new BadRequestException(
                        "Seat " + seat + " is already booked.");
            }
        }

        // Save all seats
        List<String> selectedSeats = new ArrayList<>();

        LocalDateTime now = LocalDateTime.now();

        for (String seat : request.getSeatNumbers()) {

            SeatSelection selection = new SeatSelection();

            selection.setFlightDate(flightDate);
            selection.setSeatNumber(seat);
            selection.setSelectionTime(now);

            seatSelectionRepository.save(selection);

            selectedSeats.add(seat);
        }

        // Update available seats
        flightDate.setAvailableSeats(
                flightDate.getAvailableSeats() - selectedSeats.size());

        flightDateRepository.save(flightDate);

        // Build response
        SeatSelectionResponse response = new SeatSelectionResponse();

        response.setFlightDateId(flightDate.getFlightDateId());
        response.setFlightNumber(flightDate.getFlight().getFlightNumber());
        response.setAirlineName(flightDate.getFlight().getAirlineName());
        response.setSelectedSeats(selectedSeats);
        response.setSelectionTime(now);

        return response;
    }

    @Override
    public List<String> getBookedSeats(Long flightDateId) {

        List<SeatSelection> selections =
                seatSelectionRepository.findByFlightDateFlightDateId(flightDateId);

        List<String> bookedSeats = new ArrayList<>();

        for (SeatSelection selection : selections) {
            bookedSeats.add(selection.getSeatNumber());
        }

        return bookedSeats;
    }
}