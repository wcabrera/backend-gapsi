package com.gapsi.backend.welcome.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Patron de diseno aplicado: Builder Pattern
 *
 * DTO para la respuesta del mensaje de bienvenida.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class WelcomeResponseDto {

    /**
     * Mensaje de bienvenida para el usuario.
     */
    private String mensaje;
}
