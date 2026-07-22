package com.example.flight_booking_system.service.impl;
 
import java.util.List;
import java.util.stream.Collectors;
 
import org.springframework.stereotype.Service;
 
import com.example.flight_booking_system.dto.admin.AdminBookingResponse;
import com.example.flight_booking_system.entity.Booking;
import com.example.flight_booking_system.enums.BookingStatus;
import com.example.flight_booking_system.exception.ResourceNotFoundException;
import com.example.flight_booking_system.repository.BookingRepository;
import com.example.flight_booking_system.repository.UserRepository;
import com.example.flight_booking_system.service.AdminBookingService;

import jakarta.persistence.Id;
 
@Service
public class AdminBookingServiceImpl implements AdminBookingService {
 
    private final BookingRepository bookingRepository;
    private final UserRepository userRepository;
 
    public AdminBookingServiceImpl(
            BookingRepository bookingRepository,
            UserRepository userRepository) {
 
        this.bookingRepository = bookingRepository;
        this.userRepository = userRepository;
    }
 
    @Override
    public List<AdminBookingResponse> getAllBookings() {
 
        return bookingRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
 
    }
 
    @Override
    public AdminBookingResponse getBookingById(Long bookingId) {
 
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Booking not found with ID : " + bookingId));
 
        return mapToResponse(booking);
 
    }
 
    @Override
    public List<AdminBookingResponse> getBookingsByUser(Long userId) {
 
        userRepository.findById(userId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "User not found with ID : " + userId));
 
        return bookingRepository.findByUserId(userId)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
 
    }
 
    @Override
    public AdminBookingResponse cancelBooking(Long bookingId) {
 
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Booking not found with ID : " + bookingId));
 
        booking.setBookingStatus(BookingStatus.CANCELLED);
 
        booking = bookingRepository.save(booking);
 
        return mapToResponse(booking);
 
    }
 
    // ================= Mapper =================
 
    private AdminBookingResponse mapToResponse(Booking booking) {
 
        AdminBookingResponse response = new AdminBookingResponse();
 
        response.setBookingId(booking.getBookingId());
 
        response.setBookingReference(
                booking.getBookingReference());
 
        response.setCustomerName(
                booking.getUser().getFirstName() + " "
                        + booking.getUser().getLastName());
 
        response.setCustomerEmail(
                booking.getUser().getEmail());
 
        response.setFlightNumber(
                booking.getFlightDate()
                        .getFlight()
                        .getFlightNumber());
 
        response.setSourceCity(
                booking.getFlightDate()
                        .getFlight()
                        .getSourceAirport()
                        .getCity());
 
        response.setDestinationCity(
                booking.getFlightDate()
                        .getFlight()
                        .getDestinationAirport()
                        .getCity());
 
        response.setJourneyDate(
                booking.getFlightDate()
                        .getJourneyDate());
 
        response.setPassengerCount(
                booking.getPassengers().size());
 
        response.setTotalFare(
                booking.getTotalFare());
 
        response.setBookingStatus(
                booking.getBookingStatus());
 
        response.setBookingDate(
                booking.getBookingDate());
 
        return response;
    }
}