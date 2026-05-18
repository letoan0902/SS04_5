package org.example.ss04_5.service;

import org.example.ss04_5.dto.BookingRequest;
import org.example.ss04_5.dto.PassengerUpdateRequest;
import org.example.ss04_5.entity.Booking;
import org.example.ss04_5.entity.Trip;
import org.example.ss04_5.repository.BookingRepository;
import org.example.ss04_5.repository.TripRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class BookingService {

    private final BookingRepository bookingRepository;
    private final TripRepository tripRepository;

    @Transactional
    public Booking createBooking(BookingRequest request) {
        Trip trip = tripRepository.findById(request.getTripId())
                .orElseThrow(() -> new RuntimeException("Trip not found with id: " + request.getTripId()));

        if (trip.getAvailableSeats() <= 0) {
            throw new RuntimeException("No available seats for this trip");
        }

        trip.setAvailableSeats(trip.getAvailableSeats() - 1);
        tripRepository.save(trip);

        Booking booking = Booking.builder()
                .trip(trip)
                .passengerName(request.getPassengerName())
                .phone(request.getPhone())
                .bookingTime(LocalDateTime.now())
                .status(Booking.BookingStatus.CONFIRMED)
                .build();

        return bookingRepository.save(booking);
    }

    @Transactional
    public void cancelBooking(Long id) {
        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Booking not found with id: " + id));

        if (booking.getStatus() == Booking.BookingStatus.CANCELLED) {
            throw new RuntimeException("Booking is already cancelled");
        }

        booking.setStatus(Booking.BookingStatus.CANCELLED);
        bookingRepository.save(booking);

        // Restore available seat
        Trip trip = booking.getTrip();
        trip.setAvailableSeats(trip.getAvailableSeats() + 1);
        tripRepository.save(trip);
    }

    @Transactional
    public Optional<Booking> updatePassengerInfo(Long id, PassengerUpdateRequest request) {
        return bookingRepository.findById(id).map(booking -> {
            booking.setPassengerName(request.getPassengerName());
            booking.setPhone(request.getPhone());
            return bookingRepository.save(booking);
        });
    }
}
