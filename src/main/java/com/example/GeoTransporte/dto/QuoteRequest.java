package com.example.GeoTransporte.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

@Schema(description = "Solicitud de cotización de ruta de transporte")
public class QuoteRequest {

    @Schema(description = "Coordenadas del punto de origen", required = true, example = "{\"lat\": 20.0853, \"lng\": -98.3633}")
    @NotNull
    @Valid
    public LatLngDto origin;

    @Schema(description = "Coordenadas del punto de destino", required = true, example = "{\"lat\": 20.0920, \"lng\": -98.3700}")
    @NotNull
    @Valid
    public LatLngDto destination;

    @Schema(
            description = "Tipo de día para calcular horarios",
            allowableValues = {"WEEKDAY", "SAT", "SUN"},
            defaultValue = "WEEKDAY",
            example = "WEEKDAY"
    )
    public String dayType = "WEEKDAY";

    @Schema(
            description = "Tipo de transporte preferido",
            allowableValues = {"COLECTIVA", "AUTOBUS", "ANY"},
            defaultValue = "ANY",
            example = "ANY"
    )
    public String transport = "ANY";
}
