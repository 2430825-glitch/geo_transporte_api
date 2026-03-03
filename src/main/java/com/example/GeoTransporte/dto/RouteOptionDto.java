package com.example.GeoTransporte.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import java.util.List;

@Schema(description = "Opción de ruta de transporte con detalles completos")
public class RouteOptionDto {

    @Schema(description = "Identificador único de la ruta", example = "R1")
    public String routeId;

    @Schema(description = "Nombre de la ruta", example = "Centro - Jardines")
    public String routeName;

    @Schema(description = "Tipo de transporte", example = "COLECTIVA")
    public String type;

    @Schema(description = "Información de tarifa")
    public FareDto fare;

    @Schema(description = "Información de horarios")
    public ScheduleDto schedule;

    @Schema(description = "Parada donde se aborda")
    public StopDto boardStop;

    @Schema(description = "Parada donde se desciende")
    public StopDto alightStop;

    @Schema(description = "Paradas intermedias en el recorrido")
    public List<StopDto> stopsInBetween;

    @Schema(description = "Tiempo estimado de espera en minutos", example = "5")
    public int estimatedWaitMin;

    @Schema(description = "Cantidad de paradas en el recorrido", example = "8")
    public int stopCount;

    @Schema(description = "Tiempo estimado por parada en segundos", example = "30")
    public int secondsPerStop = 30;
}
