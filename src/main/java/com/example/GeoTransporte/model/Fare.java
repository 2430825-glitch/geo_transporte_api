package com.example.GeoTransporte.model;

import jakarta.persistence.*;

@Entity
@Table(name="fares")
public class Fare {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(optional = false)
    @JoinColumn(name="route_id", unique = true)
    private Route route;

    @Column(nullable = false)
    private int cash;

    private Integer student;
    private Integer senior;

    public Fare() {}

    public Fare(Route route, int cash, Integer student, Integer senior) {
        this.route = route;
        this.cash = cash;
        this.student = student;
        this.senior = senior;
    }

    public Long getId() { return id; }

    public Route getRoute() { return route; }
    public void setRoute(Route route) { this.route = route; }

    public int getCash() { return cash; }
    public void setCash(int cash) { this.cash = cash; }

    public Integer getStudent() { return student; }
    public void setStudent(Integer student) { this.student = student; }

    public Integer getSenior() { return senior; }
    public void setSenior(Integer senior) { this.senior = senior; }
}