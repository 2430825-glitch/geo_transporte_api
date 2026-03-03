package com.example.GeoTransporte.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import java.util.ArrayList;
import java.util.List;

@Schema(description = "Respuesta con opciones de rutas de transporte")
public class QuoteResponse {

    @Schema(description = "Mejores opciones de ruta ordenadas por puntaje")
    public List<RouteOptionDto> best = new ArrayList<>();

    @Schema(description = "Rutas alternativas disponibles")
    public List<RouteOptionDto> alternatives = new ArrayList<>();
}
