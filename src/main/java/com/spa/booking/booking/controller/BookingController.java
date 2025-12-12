package com.spa.booking.booking.controller;

import com.spa.booking.booking.dto.BookingResponse;
import com.spa.booking.booking.dto.CancelBookingRequest;
import com.spa.booking.booking.dto.CreateBookingRequest;
import com.spa.booking.booking.service.BookingService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/bookings")
public class BookingController {
    private final BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @PostMapping
    public ResponseEntity<BookingResponse> createBooking(@Valid @RequestBody CreateBookingRequest request) {
        BookingResponse response = bookingService.createBooking(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<BookingResponse> getBookingById(@PathVariable String id) {
        BookingResponse response = bookingService.getBookingById(id);

        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @GetMapping
    public ResponseEntity<List<BookingResponse>> getBookingsByUserId(@RequestParam("userId") String userId) {
        List<BookingResponse> response = bookingService.getBookingsByUserId(userId);

        return ResponseEntity.ok(response);
    }

    @PostMapping("/cancel")
    public ResponseEntity<BookingResponse> cancelBooking(@Valid @RequestBody CancelBookingRequest request) {
        BookingResponse response = bookingService.cancelBooking(request);

        return ResponseEntity.status(HttpStatus.OK).body(response);
    }
}
