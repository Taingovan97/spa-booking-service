package com.spa.booking.booking.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;
import lombok.Getter;

import java.math.BigDecimal;

@Data
public class CreateBookingRequest {
    @Getter
    @NotNull
    private String userId;

    @NotNull
    private String spaServiceId;

    @NotNull
    private String slotId;

    @NotNull
    @Positive
    private BigDecimal totalPrice;

}
