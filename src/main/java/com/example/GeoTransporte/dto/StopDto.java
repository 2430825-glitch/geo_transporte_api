package com.example.GeoTransporte.dto;

public class StopDto {
    public Long id;
    public String name;
    public double lat;
    public double lng;

    public StopDto() {}
    public StopDto(Long id, String name, double lat, double lng) {
        this.id = id; this.name = name; this.lat = lat; this.lng = lng;
    }
}
