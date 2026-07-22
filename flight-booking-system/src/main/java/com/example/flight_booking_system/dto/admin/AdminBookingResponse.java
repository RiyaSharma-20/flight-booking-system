package com.example.flight_booking_system.dto.admin;
 
import java.time.LocalDate;
import java.time.LocalDateTime;
 
import com.example.flight_booking_system.enums.BookingStatus;
 
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
 
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AdminBookingResponse {
 
    private Long bookingId;
 
    private String bookingReference;
 
    private String customerName;
 
    private String customerEmail;
 
    private String flightNumber;
 
    private String sourceCity;
 
    private String destinationCity;
 
    private LocalDate journeyDate;
 
    private Integer passengerCount;
 
    private Double totalFare;
 
    private BookingStatus bookingStatus;
 
    private LocalDateTime bookingDate;
 
}