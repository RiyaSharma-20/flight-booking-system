package com.example.flight_booking_system.service;

import java.util.List;

import com.example.flight_booking_system.dto.booking.BookingRequest;
import com.example.flight_booking_system.dto.booking.BookingResponse;

public interface BookingService {

    BookingResponse createBooking(BookingRequest request);

    BookingResponse getBookingByReference(String bookingReference);

    List<BookingResponse> getBookingsByUserId(Long userId);

} 