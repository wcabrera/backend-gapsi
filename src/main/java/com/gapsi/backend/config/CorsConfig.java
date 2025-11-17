package com.gapsi.backend.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * Configuracion global de CORS (Cross-Origin Resource Sharing).
 *
 * Permite que aplicaciones frontend (React, Angular, Vue, etc.) ejecutandose
 * en diferentes puertos o dominios puedan consumir la API REST.
 *
 * Principios de Clean Code aplicados:
 * - Configuracion centralizada (Single Responsibility)
 * - Parametros configurables desde application.yml
 * - Documentacion clara del proposito
 */
@Configuration
public class CorsConfig {

    /**
     * Configura CORS para todos los endpoints de la aplicacion.
     *
     * Permite:
     * - Origenes: localhost:3000 (frontend), localhost:4200 (Angular), etc.
     * - Metodos: GET, POST, PUT, DELETE, OPTIONS
     * - Headers: Todos los headers necesarios
     * - Credentials: Permite enviar cookies y headers de autenticacion
     *
     * @return WebMvcConfigurer con la configuracion CORS
     */
    @Bean
    public WebMvcConfigurer corsConfigurer() {
        return new WebMvcConfigurer() {
            @Override
            public void addCorsMappings(CorsRegistry registry) {
                registry.addMapping("/**")  // Aplica a todos los endpoints
                        .allowedOrigins(
                                "http://localhost:3000",    // React
                                "http://localhost:4200",    // Angular
                                "http://localhost:5173",    // Vite
                                "http://localhost:8081"     // Otros frontends
                        )
                        .allowedMethods(
                                "GET",
                                "POST",
                                "PUT",
                                "DELETE",
                                "OPTIONS",
                                "PATCH"
                        )
                        .allowedHeaders("*")  // Permite todos los headers
                        .allowCredentials(true)  // Permite cookies y autenticacion
                        .maxAge(3600);  // Cache de preflight por 1 hora
            }
        };
    }
}
