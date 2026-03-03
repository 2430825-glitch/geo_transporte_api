package com.example.GeoTransporte;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class GeoTransporteApplication {

	private static final Logger logger = LoggerFactory.getLogger(GeoTransporteApplication.class);

	public static void main(String[] args) {
		logger.info("=== Iniciando GeoTransporte Application ===");
		SpringApplication.run(GeoTransporteApplication.class, args);
		logger.info("=== GeoTransporte Application iniciada correctamente ===");
	}

}
