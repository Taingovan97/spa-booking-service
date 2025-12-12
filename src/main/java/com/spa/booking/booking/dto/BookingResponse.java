package com.spa.booking.booking.dto;

import com.spa.booking.booking.domain.entity.Booking;
import com.spa.booking.booking.domain.entity.BookingStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class BookingResponse {
    private String id;
    private String userId;
    private String spaServiceId;
    private String slotId;
    private BookingStatus status;
    private BigDecimal totalPrice;
    private LocalDateTime bookingTime;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public static BookingResponse fromEntity(Booking booking) {
        BookingResponse response = new BookingResponse();
        response.id = booking.getId();
        response.userId = booking.getUserId();
        response.spaServiceId = booking.getSpaServiceId();
        response.slotId = booking.getSlotId();
        response.status = booking.getStatus();
        response.totalPrice = booking.getTotalPrice();
        response.bookingTime = booking.getBookingTime();
        response.createdAt = booking.getCreatedAt();
        response.updatedAt = booking.getUpdatedAt();
        return response;
    }
}
