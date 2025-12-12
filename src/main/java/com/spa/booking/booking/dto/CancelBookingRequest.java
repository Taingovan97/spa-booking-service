package com.spa.booking.booking.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CancelBookingRequest {
    @NotNull
    private String bookingId;           // id of booking record

    @NotNull
    private String userId;
}
