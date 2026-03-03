package com.example.GeoTransporte.model;

import jakarta.persistence.*;

@Entity
@Table(name="schedules",
        uniqueConstraints = @UniqueConstraint(columnNames = {"route_id","day_type"}))
public class Schedule {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name="route_id")
    private Route route;

    @Column(name="day_type", nullable = false, length = 20)
    private String dayType; // WEEKDAY / SAT / SUN

    @Column(nullable = false, length = 5)
    private String startTime; // "06:00"

    @Column(nullable = false, length = 5)
    private String endTime; // "22:00"

    @Column(nullable = false)
    private int frequencyMin; // cada cuantos min pasa

    public Schedule() {}

    public Schedule(Route route, String dayType, String startTime, String endTime, int frequencyMin) {
        this.route = route;
        this.dayType = dayType;
        this.startTime = startTime;
        this.endTime = endTime;
        this.frequencyMin = frequencyMin;
    }

    public Long getId() { return id; }

    public Route getRoute() { return route; }
    public void setRoute(Route route) { this.route = route; }

    public String getDayType() { return dayType; }
    public void setDayType(String dayType) { this.dayType = dayType; }

    public String getStartTime() { return startTime; }
    public void setStartTime(String startTime) { this.startTime = startTime; }

    public String getEndTime() { return endTime; }
    public void setEndTime(String endTime) { this.endTime = endTime; }

    public int getFrequencyMin() { return frequencyMin; }
    public void setFrequencyMin(int frequencyMin) { this.frequencyMin = frequencyMin; }
}