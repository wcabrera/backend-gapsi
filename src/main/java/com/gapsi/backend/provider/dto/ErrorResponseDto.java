package com.gapsi.backend.provider.dto;

import lombok.*;

import java.time.LocalDateTime;

/**
 * DTO para respuestas de error estandarizadas.
 *
 * Facilita el manejo consistente de errores en toda la aplicación,
 * proporcionando información útil al cliente sobre qué salió mal.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ErrorResponseDto {

    private LocalDateTime timestamp;
    private int status;
    private String error;
    private String message;
    private String path;
}
