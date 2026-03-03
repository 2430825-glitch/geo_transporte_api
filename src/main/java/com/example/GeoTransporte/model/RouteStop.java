package com.example.GeoTransporte.model;

import jakarta.persistence.*;

@Entity
@Table(name="route_stops",
        uniqueConstraints = @UniqueConstraint(columnNames = {"route_id","stop_order"}))
public class RouteStop {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name="route_id")
    private Route route;

    @ManyToOne(optional = false)
    @JoinColumn(name="stop_id")
    private Stop stop;

    @Column(name="stop_order", nullable = false)
    private int stopOrder;

    public RouteStop() {}

    public RouteStop(Route route, Stop stop, int stopOrder) {
        this.route = route;
        this.stop = stop;
        this.stopOrder = stopOrder;
    }

    public Long getId() { return id; }

    public Route getRoute() { return route; }
    public void setRoute(Route route) { this.route = route; }

    public Stop getStop() { return stop; }
    public void setStop(Stop stop) { this.stop = stop; }

    public int getStopOrder() { return stopOrder; }
    public void setStopOrder(int stopOrder) { this.stopOrder = stopOrder; }
}
