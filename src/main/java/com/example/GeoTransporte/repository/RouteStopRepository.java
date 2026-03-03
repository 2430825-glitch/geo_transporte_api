package com.example.GeoTransporte.repository;

import com.example.GeoTransporte.model.RouteStop;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RouteStopRepository extends JpaRepository<RouteStop, Long> {
    List<RouteStop> findByRoute_IdOrderByStopOrderAsc(String routeId);
}
