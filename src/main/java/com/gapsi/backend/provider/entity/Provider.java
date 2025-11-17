package com.gapsi.backend.provider.entity;

import jakarta.persistence.*;
import lombok.*;

/**
 * Patrón de diseño aplicado: Builder Pattern (a través de Lombok @Builder)
 *
 * Explicación:
 * El patrón Builder permite construir objetos complejos paso a paso.
 * Con Lombok @Builder, evitamos constructores con múltiples parámetros
 * y mejoramos la legibilidad del código al crear instancias.
 *
 */
@Entity
@Table(name = "providers")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Provider {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 100)
    private String nombre;

    @Column(name = "razon_social", length = 200)
    private String razonSocial;

    @Column(length = 300)
    private String direccion;

    @Column(name = "tax_id", length = 50)
    private String taxId;

    @Column(length = 20)
    private String telefono;

    @Column(length = 100)
    private String email;
}
