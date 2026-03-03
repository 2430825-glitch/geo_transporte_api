package com.example.GeoTransporte.repository;


import com.example.GeoTransporte.model.Fare;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface FareRepository extends JpaRepository<Fare, Long> {
    Optional<Fare> findByRoute_Id(String routeId);
}
