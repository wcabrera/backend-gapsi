package com.gapsi.backend.provider.dto;

import lombok.*;

/**
 * Patrón de diseño aplicado: Builder Pattern (a través de Lombok @Builder)
 *
 * Explicación:
 * DTO para enviar datos al cliente como respuesta.
 * Encapsula la información que se desea exponer del Provider,
 * ocultando detalles internos de la entidad.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProviderResponseDto {

    private Long id;
    private String nombre;
    private String razonSocial;
    private String direccion;
    private String taxId;
    private String telefono;
    private String email;
}
