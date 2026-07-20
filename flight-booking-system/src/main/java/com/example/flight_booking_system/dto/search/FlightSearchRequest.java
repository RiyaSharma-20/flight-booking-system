package com.example.flight_booking_system.dto.search;

import java.time.LocalDate;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotNull;

public class FlightSearchRequest {

    @NotNull(message = "Source Airport is required")
    private Long sourceAirportId;

    @NotNull(message = "Destination Airport is required")
    private Long destinationAirportId;

    @NotNull(message = "Journey Date is required")
    @FutureOrPresent(message = "Journey Date cannot be in the past")
    private LocalDate journeyDate;

    public FlightSearchRequest() {
    }

    public Long getSourceAirportId() {
        return sourceAirportId;
    }

    public void setSourceAirportId(Long sourceAirportId) {
        this.sourceAirportId = sourceAirportId;
    }

    public Long getDestinationAirportId() {
        return destinationAirportId;
    }

    public void setDestinationAirportId(Long destinationAirportId) {
        this.destinationAirportId = destinationAirportId;
    }

    public LocalDate getJourneyDate() {
        return journeyDate;
    }

    public void setJourneyDate(LocalDate journeyDate) {
        this.journeyDate = journeyDate;
    }
}