package com.spa.booking.booking.repository;

import com.spa.booking.booking.domain.entity.Booking;
import com.spa.booking.booking.domain.entity.BookingStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
public interface BookingRepository extends JpaRepository<Booking, String> {
    Booking findByBookingId(String bookingId);
    List<Booking> findByUserId(String userId);
    List<Booking> findByStatus(BookingStatus status);
}
