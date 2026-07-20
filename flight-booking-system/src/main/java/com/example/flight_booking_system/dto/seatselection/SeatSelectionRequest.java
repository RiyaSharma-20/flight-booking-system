package com.example.flight_booking_system.dto.seatselection;

import java.util.List;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class SeatSelectionRequest {

    @NotNull(message = "Flight Date Id is required")
    private Long flightDateId;

    @NotEmpty(message = "Please select at least one seat")
    private List<String> seatNumbers;


}