package com.gapsi.backend.provider.validation;

import com.gapsi.backend.provider.dto.ProviderRequestDto;

/**
 * Patrón de diseño aplicado: Strategy Pattern
 *
 * Explicación:
 * El patrón Strategy define una familia de algoritmos, encapsula cada uno
 * y los hace intercambiables. Strategy permite que el algoritmo varíe
 * independientemente de los clientes que lo usan.
 *
 */
public interface ValidationStrategy {

    /**
     * Valida un ProviderRequestDto según la estrategia específica.
     *
     * @param provider DTO a validar
     * @throws RuntimeException si la validación falla
     */
    void validate(ProviderRequestDto provider);

    /**
     * Nombre descriptivo de la estrategia de validación.
     *
     * @return nombre de la estrategia
     */
    String getStrategyName();
}
