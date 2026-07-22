package com.example.flight_booking_system.dto.admin;
 
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
 
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AdminDashboardResponse {
 
    // Dashboard Statistics
    private Long totalUsers;
 
    private Long totalFlights;
 
    private Long totalFlightDates;
 
    private Long totalBookings;
 
    private Long totalTickets;
 
    private Double totalRevenue;
 
    private Long activeFlights;
 
}