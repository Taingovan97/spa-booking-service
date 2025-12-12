package com.spa.booking.booking.service;

import com.spa.booking.booking.domain.entity.Booking;
import com.spa.booking.booking.domain.entity.BookingStatus;
import com.spa.booking.booking.dto.BookingResponse;
import com.spa.booking.booking.dto.CancelBookingRequest;
import com.spa.booking.booking.dto.CreateBookingRequest;
import com.spa.booking.booking.repository.BookingRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class BookingService {
    private final BookingRepository bookingRepository;

    public BookingService(BookingRepository bookingRepository) {
        this.bookingRepository = bookingRepository;
    }

    @Transactional
    public BookingResponse createBooking(CreateBookingRequest createBookingRequest) {
        Booking booking = new Booking(
                createBookingRequest.getUserId(),
                createBookingRequest.getSpaServiceId(),
                createBookingRequest.getSlotId(),
                createBookingRequest.getTotalPrice()
        );

        Booking saved = bookingRepository.save(booking);
        return BookingResponse.fromEntity(saved);
    }

    @Transactional(readOnly = true)
    public BookingResponse getBookingById(String bookingId) {
        Booking booking = bookingRepository.findById(bookingId).orElseThrow(() -> new IllegalArgumentException("Booking not found: " + bookingId));
        return BookingResponse.fromEntity(booking);
    }

    @Transactional(readOnly = true)
    public List<BookingResponse> getBookingsByUserId(String userId) {
        List<Booking> bookings = bookingRepository.findByUserId(userId);
        return bookings.stream().map(BookingResponse::fromEntity).collect(Collectors.toList());
    }

    @Transactional
    public BookingResponse cancelBooking(CancelBookingRequest request) {
        Booking booking = bookingRepository.findById(request.getBookingId()).orElseThrow(() -> new IllegalArgumentException("Booking not found: " + request.getBookingId()));

        if (booking.getStatus() == BookingStatus.CANCELLED) {
            return BookingResponse.fromEntity(booking);
        }

        // TODO: check quyền: request.getUserId() == booking.getUserId() (nếu cần)
        booking.cancel();

        Booking saved = bookingRepository.save(booking);
        // TODO: publish BookingCancelledEvent (Kafka/RabbitMQ) cho notification-service
        return BookingResponse.fromEntity(saved);
    }
}
