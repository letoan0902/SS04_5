package org.example.ss04_5.repository;

import org.example.ss04_5.entity.Trip;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TripRepository extends JpaRepository<Trip, Long> {

    List<Trip> findByOriginIgnoreCaseAndDestinationIgnoreCase(String origin, String destination);
}
