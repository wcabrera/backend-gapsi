package com.gapsi.backend.provider.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

/**
 * Patrón de diseño aplicado: Builder Pattern (a través de Lombok @Builder)
 *
 * Explicación:
 * El patrón Builder facilita la creación de objetos DTO con validaciones,
 * especialmente útil en tests y cuando se construyen objetos con muchos campos.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProviderRequestDto {

    @NotBlank(message = "El nombre es obligatorio")
    @Size(min = 3, max = 100, message = "El nombre debe tener entre 3 y 100 caracteres")
    private String nombre;

    @Size(max = 200, message = "La razón social no puede exceder 200 caracteres")
    private String razonSocial;

    @Size(max = 300, message = "La dirección no puede exceder 300 caracteres")
    private String direccion;

    @Size(max = 50, message = "El tax ID no puede exceder 50 caracteres")
    private String taxId;

    @Size(max = 20, message = "El teléfono no puede exceder 20 caracteres")
    private String telefono;

    @Email(message = "El email debe ser válido")
    @Size(max = 100, message = "El email no puede exceder 100 caracteres")
    private String email;
}
