package com.example.GeoTransporte.repository;

import com.example.GeoTransporte.model.Schedule;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ScheduleRepository extends JpaRepository<Schedule, Long> {
    Optional<Schedule> findByRoute_IdAndDayTypeIgnoreCase(String routeId, String dayType);
}
