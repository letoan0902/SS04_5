package org.example.ss04_5.service;

import org.example.ss04_5.entity.Trip;
import org.example.ss04_5.repository.TripRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class TripService {

    private final TripRepository tripRepository;

    public List<Trip> getAllTrips() {
        return tripRepository.findAll();
    }

    public Optional<Trip> getTripById(Long id) {
        return tripRepository.findById(id);
    }

    public List<Trip> searchTrips(String origin, String destination) {
        return tripRepository.findByOriginIgnoreCaseAndDestinationIgnoreCase(origin, destination);
    }
}
