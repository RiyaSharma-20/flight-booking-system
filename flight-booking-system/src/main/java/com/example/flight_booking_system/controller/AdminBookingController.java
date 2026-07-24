package com.example.flight_booking_system.controller;
 
import java.util.List;
 
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
 
import com.example.flight_booking_system.dto.admin.AdminBookingResponse;
import com.example.flight_booking_system.service.AdminBookingService;
 
@RestController
@RequestMapping("/api/admin/bookings")
@CrossOrigin(origins = "*")
public class AdminBookingController {
 
    private final AdminBookingService adminBookingService;
 
    public AdminBookingController(
            AdminBookingService adminBookingService) {
 
        this.adminBookingService = adminBookingService;
    }
 
    @GetMapping
    public ResponseEntity<List<AdminBookingResponse>> getAllBookings() {
 
        return ResponseEntity.ok(
                adminBookingService.getAllBookings());
 
    }
 
    @GetMapping("/{bookingId}")
    public ResponseEntity<AdminBookingResponse> getBookingById(
            @PathVariable Long bookingId) {
 
        return ResponseEntity.ok(
                adminBookingService.getBookingById(bookingId));
 
    }
 
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<AdminBookingResponse>> getBookingsByUser(
            @PathVariable Long userId) {
 
        return ResponseEntity.ok(
                adminBookingService.getBookingsByUser(userId));
 
    }
 
    @PutMapping("/{bookingId}/cancel")
    public ResponseEntity<AdminBookingResponse> cancelBooking(
            @PathVariable Long bookingId) {
 
        return ResponseEntity.ok(
                adminBookingService.cancelBooking(bookingId));
 
    }
 
}
 