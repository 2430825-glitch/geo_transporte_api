package com.example.GeoTransporte.repository;

import com.example.GeoTransporte.model.Route;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface RouteRepository extends JpaRepository<Route, String> {

    List<Route> findByActiveTrue();
    List<Route> findByActiveTrueAndTypeIgnoreCase(String type);

}
