package com.example.flight_booking_system.dto.dashboard;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class DashboardResponse {

    private Long totalUsers;

    private Long totalAirports;

    private Long totalFlights;

    private Long totalFlightDates;

    private Long totalBookings;

    private Long totalTickets;

    private Long totalAdditionalServices;

    private Double totalRevenue;

}