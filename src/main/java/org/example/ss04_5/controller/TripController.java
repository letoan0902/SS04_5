package org.example.ss04_5.controller;

import org.example.ss04_5.entity.Trip;
import org.example.ss04_5.service.TripService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/trips")
@RequiredArgsConstructor
public class TripController {

    private final TripService tripService;

    /**
     * Lấy danh sách tất cả chuyến xe có sẵn
     */
    @GetMapping
    public ResponseEntity<List<Trip>> getAllTrips() {
        return ResponseEntity.ok(tripService.getAllTrips());
    }

    /**
     * Lấy thông tin chi tiết một chuyến xe theo ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<Trip> getTripById(@PathVariable Long id) {
        return tripService.getTripById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * Tìm chuyến xe theo tuyến đường (origin -> destination)
     */
    @GetMapping("/search")
    public ResponseEntity<List<Trip>> searchTrips(
            @RequestParam String origin,
            @RequestParam String destination) {
        return ResponseEntity.ok(tripService.searchTrips(origin, destination));
    }
}
