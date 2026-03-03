package com.example.GeoTransporte.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;

@Schema(description = "Coordenadas geográficas (latitud y longitud)")
public class LatLngDto {

    @Schema(description = "Latitud", example = "20.0853", required = true)
    @NotNull
    public Double lat;

    @Schema(description = "Longitud", example = "-98.3633", required = true)
    @NotNull
    public Double lng;
}
