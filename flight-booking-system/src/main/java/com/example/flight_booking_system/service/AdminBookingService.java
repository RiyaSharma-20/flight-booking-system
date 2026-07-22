package com.example.flight_booking_system.service;
 
import java.util.List;
 
import com.example.flight_booking_system.dto.admin.AdminBookingResponse;
 
public interface AdminBookingService {
 
    List<AdminBookingResponse> getAllBookings();
 
    AdminBookingResponse getBookingById(Long bookingId);
 
    List<AdminBookingResponse> getBookingsByUser(Long userId);
 
    AdminBookingResponse cancelBooking(Long bookingId);
 
}