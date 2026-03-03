package com.example.GeoTransporte.model;

import jakarta.persistence.*;

@Entity
@Table(name = "routes")
public class Route {

    @Id
    @Column(length = 20)
    private String id;

    @Column(name="name")
    private String name;

    @Column(nullable = false, length = 20)
    private String type; // COLECTIVA o AUTOBUS

    @Column(nullable = false)
    private boolean active = true;

    public Route() {}

    public Route(String id, String name, String type, boolean active) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.active = active;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }
}