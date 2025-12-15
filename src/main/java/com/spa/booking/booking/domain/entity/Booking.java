package com.spa.booking.booking.domain.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "bookings")
@Data
public class Booking {
    @Id
    @GeneratedValue
    private String id;

    @Column(nullable = false)
    private String userId;

    @Column(nullable = false)
    private String spaServiceId;      // id of spa service

    @Column(nullable = false)
    private String slotId;            // id of a specific time slot

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private BookingStatus status;

    @Column(nullable = false)
    private BigDecimal totalPrice;

    @Column(nullable = false)
    private LocalDateTime bookingTime;

    @Column(nullable = false)
    private LocalDateTime createdAt;

    @Column(nullable = false)
    private LocalDateTime updatedAt;

    protected Booking() {
    }

    public Booking(String userId, String spaServiceId, String slotId, BigDecimal totalPrice) {
        this.userId = userId;
        this.spaServiceId = spaServiceId;
        this.slotId = slotId;
        this.totalPrice = totalPrice;
        this.status = BookingStatus.PENDING;
        this.bookingTime = LocalDateTime.now();
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    public void onUpdate() {
        this.updatedAt = LocalDateTime.now();
    }

    public void confirm() {
        this.status = BookingStatus.CONFIRMED;
        this.updatedAt = LocalDateTime.now();
    }

    public void cancel() {
        this.status = BookingStatus.CANCELLED;
        this.updatedAt = LocalDateTime.now();
    }


}
