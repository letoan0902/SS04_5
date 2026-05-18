package org.example.ss04_5.controller;

import org.example.ss04_5.dto.BookingRequest;
import org.example.ss04_5.dto.PassengerUpdateRequest;
import org.example.ss04_5.entity.Booking;
import org.example.ss04_5.service.BookingService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/bookings")
@RequiredArgsConstructor
public class BookingController {

    private final BookingService bookingService;

    /**
     * Đặt vé mới cho một chuyến xe cụ thể
     */
    @PostMapping
    public ResponseEntity<Booking> createBooking(@RequestBody BookingRequest request) {
        Booking booking = bookingService.createBooking(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(booking);
    }

    /**
     * Hủy vé đã đặt
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> cancelBooking(@PathVariable Long id) {
        bookingService.cancelBooking(id);
        return ResponseEntity.noContent().build();
    }

    /**
     * Cập nhật thông tin hành khách trên vé (họ tên, số điện thoại)
     */
    @PutMapping("/{id}/passenger")
    public ResponseEntity<Booking> updatePassenger(
            @PathVariable Long id,
            @RequestBody PassengerUpdateRequest request) {
        return bookingService.updatePassengerInfo(id, request)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}
