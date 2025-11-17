package com.gapsi.backend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

/**
 * Clase principal de la aplicación Backend GAPSI.
 *
 * Sistema de mantenimiento de proveedores implementado con:
 * - Spring Boot 3.x
 * - JDK 17
 * - H2 Database (en memoria)
 * - Clean Architecture & Clean Code
 * - Patrones de Diseño documentados
 *
 * @author William - GAPSI Interview Project
 */
@SpringBootApplication
@EnableJpaRepositories(basePackages = "com.gapsi.backend.provider.repository")
@EntityScan(basePackages = "com.gapsi.backend.provider.entity")
public class BackendGapsiApplication {

    public static void main(String[] args) {
        SpringApplication.run(BackendGapsiApplication.class, args);
    }

}
