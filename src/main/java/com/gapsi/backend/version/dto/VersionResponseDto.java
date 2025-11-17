package com.gapsi.backend.version.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Patron de diseno aplicado: Builder Pattern
 *
 * DTO para la respuesta de la version de la aplicacion.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class VersionResponseDto {

    /**
     * Numero de version de la aplicacion.
     */
    private String version;

    /**
     * Nombre de la aplicacion.
     */
    private String nombre;
}
