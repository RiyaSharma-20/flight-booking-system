package com.example.flight_booking_system.service.impl;

import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.flight_booking_system.dto.booking.BookingRequest;
import com.example.flight_booking_system.dto.booking.BookingResponse;
import com.example.flight_booking_system.dto.passenger.PassengerRequest;
import com.example.flight_booking_system.entity.Booking;
import com.example.flight_booking_system.entity.FlightDate;
import com.example.flight_booking_system.entity.Passenger;
import com.example.flight_booking_system.entity.User;
import com.example.flight_booking_system.enums.BookingStatus;
import com.example.flight_booking_system.exception.BadRequestException;
import com.example.flight_booking_system.exception.ResourceNotFoundException;
import com.example.flight_booking_system.repository.BookingRepository;
import com.example.flight_booking_system.repository.FlightDateRepository;
import com.example.flight_booking_system.repository.PassengerRepository;
import com.example.flight_booking_system.repository.SeatSelectionRepository;
import com.example.flight_booking_system.repository.UserRepository;
import com.example.flight_booking_system.service.BookingService;

@Service
public class BookingServiceImpl implements BookingService {

    @Autowired
    private BookingRepository bookingRepository;

    @Autowired
    private PassengerRepository passengerRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private FlightDateRepository flightDateRepository;

    @Autowired
    private SeatSelectionRepository seatSelectionRepository;

    @Override
    @Transactional
    public BookingResponse createBooking(BookingRequest request) {

        // 1. Find User
        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found."));

        // 2. Find Flight Date
        FlightDate flightDate = flightDateRepository.findById(request.getFlightDateId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Flight Date not found."));

        // 3. Validate passenger count
        if (request.getPassengers().isEmpty()) {

            throw new BadRequestException(
                    "At least one passenger is required.");

        }
 
        if (request.getPassengers().size() !=
        request.getPassengers().stream()
                .map(PassengerRequest::getSeatNumber)
                .distinct()
                .count()) {

            throw new BadRequestException(
                    "Each passenger must have a unique seat.");
        }
        // 4. Validate selected seats exist
        for (PassengerRequest passenger : request.getPassengers()) {

            boolean seatExists =
                    seatSelectionRepository
                            .existsByFlightDateFlightDateIdAndSeatNumber(
                                    request.getFlightDateId(),
                                    passenger.getSeatNumber());

            if (!seatExists) {

                throw new BadRequestException(
                        "Seat " + passenger.getSeatNumber()
                                + " is not selected.");

            }
        }

        // 5. Calculate Total Fare
        Double totalFare =
                flightDate.getFare()
                        * request.getPassengers().size();

        // 6. Create Booking Object
        Booking booking = new Booking();

        booking.setUser(user);

        booking.setFlightDate(flightDate);

        booking.setBookingReference(
                generateBookingReference());

        booking.setTotalFare(totalFare);

        booking.setBookingStatus(BookingStatus.CONFIRMED);

        booking = bookingRepository.save(booking);

        // 7. Save Passengers
        List<Passenger> passengerList =
                createPassengers(
                        booking,
                        request.getPassengers());

        passengerRepository.saveAll(passengerList);

        // 8. Delete temporary seat selections
        for (Passenger passenger : passengerList) {

            seatSelectionRepository
                    .deleteByFlightDateFlightDateIdAndSeatNumber(
                            flightDate.getFlightDateId(),
                            passenger.getSeatNumber());

        }

        // 9. Return Response
        return mapToResponse(booking, passengerList);
    }

    // ===== PART 2 =====
    // generateBookingReference()
    private String generateBookingReference() {

    DateTimeFormatter formatter =
            DateTimeFormatter.ofPattern("yyyyMMddHHmmss");

    return "FBS-" + System.currentTimeMillis();

}
    // createPassengers()
    private List<Passenger> createPassengers(
        Booking booking,
        List<PassengerRequest> passengerRequests) {

    List<Passenger> passengers = new ArrayList<>();

    for (PassengerRequest request : passengerRequests) {

        Passenger passenger = new Passenger();

        passenger.setBooking(booking);

        passenger.setFirstName(request.getFirstName());

        passenger.setLastName(request.getLastName());

        passenger.setAge(request.getAge());

        passenger.setGender(request.getGender());

        passenger.setEmail(request.getEmail());

        passenger.setPhone(request.getPhone());

        passenger.setSeatNumber(request.getSeatNumber());

        passengers.add(passenger);

    }

    return passengers;

}

    // ===== PART 3 =====
    // mapToResponse()
    private BookingResponse mapToResponse(
        Booking booking,
        List<Passenger> passengers) {

    BookingResponse response = new BookingResponse();

    response.setBookingId(booking.getBookingId());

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
            + " (" +
            booking.getFlightDate()
                    .getFlight()
                    .getSourceAirport()
                    .getAirportCode()
            + ")");

    response.setDestinationAirport(
            booking.getFlightDate()
                    .getFlight()
                    .getDestinationAirport()
                    .getCity()
            + " (" +
            booking.getFlightDate()
                    .getFlight()
                    .getDestinationAirport()
                    .getAirportCode()
            + ")");

    response.setJourneyDate(
            booking.getFlightDate().getJourneyDate());

    response.setBookingDate(
            booking.getBookingDate());

    response.setPassengerCount(
            passengers.size());

    response.setTotalFare(
            booking.getTotalFare());

    response.setBookingStatus(
            booking.getBookingStatus().name());

    List<String> seatNumbers = new ArrayList<>();

    for (Passenger passenger : passengers) {
        seatNumbers.add(passenger.getSeatNumber());
    }

    response.setSeatNumbers(seatNumbers);

    return response;
}
    // getBookingByReference()
    @Override
public BookingResponse getBookingByReference(
        String bookingReference) {

        Booking booking = bookingRepository
                .findByBookingReference(bookingReference)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Booking not found."));

        List<Passenger> passengers =
                passengerRepository.findByBookingBookingId(
                        booking.getBookingId());

        return mapToResponse(
                booking,
                passengers);
    }

    @Override
    public List<BookingResponse> getBookingsByUserId(Long userId) {
        List<Booking> bookings = bookingRepository.findByUserId(userId);

        return bookings.stream()
                .map(booking -> {
                    List<Passenger> passengers = passengerRepository
                            .findByBookingBookingId(booking.getBookingId());
                    return mapToResponse(booking, passengers);
                })
                .toList();
    }

} 