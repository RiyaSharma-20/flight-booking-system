package com.example.flight_booking_system.dto.ticket;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class TicketRequest {

    @NotNull(message = "Booking Id is required")
    private Long bookingId;

}