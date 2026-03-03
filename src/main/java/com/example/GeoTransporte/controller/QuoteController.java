package com.example.GeoTransporte.controller;


import com.example.GeoTransporte.dto.QuoteRequest;
import com.example.GeoTransporte.dto.QuoteResponse;
import com.example.GeoTransporte.service.QuoteService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@Tag(name = "Cotizaciones", description = "API para cotizar rutas de transporte público")
public class QuoteController {

    private final QuoteService quoteService;

    public QuoteController(QuoteService quoteService) {
        this.quoteService = quoteService;
    }

    @Operation(
            summary = "Cotizar ruta de transporte",
            description = "Calcula las mejores opciones de rutas de transporte público entre dos puntos, incluyendo costos, tiempos y paradas"
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Cotización generada exitosamente",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = QuoteResponse.class)
                    )
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Petición inválida - verifique los datos de entrada"
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "Error interno del servidor"
            )
    })
    @PostMapping("/quote")
    public QuoteResponse quote(@Valid @RequestBody QuoteRequest req) {
        return quoteService.quote(req);
    }

    @Operation(
            summary = "Health check",
            description = "Verifica que la API esté funcionando correctamente"
    )
    @ApiResponse(
            responseCode = "200",
            description = "API funcionando correctamente"
    )
    @GetMapping("/health")
    public String health() {
        return "OK";
    }
}
