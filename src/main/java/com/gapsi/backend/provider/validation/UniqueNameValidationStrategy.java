package com.gapsi.backend.provider.validation;

import com.gapsi.backend.provider.dto.ProviderRequestDto;
import com.gapsi.backend.provider.exception.DuplicateProviderNameException;
import com.gapsi.backend.provider.repository.ProviderRepository;
import org.springframework.stereotype.Component;

/**
 * Patrón de diseño aplicado: Strategy Pattern (Implementación concreta)
 *
 * Estrategia de validación para nombres únicos.
 * Verifica que no exista otro proveedor con el mismo nombre.
 */
@Component
public class UniqueNameValidationStrategy implements ValidationStrategy {

    private final ProviderRepository providerRepository;

    public UniqueNameValidationStrategy(ProviderRepository providerRepository) {
        this.providerRepository = providerRepository;
    }

    @Override
    public void validate(ProviderRequestDto provider) {
        String nombre = provider.getNombre();

        if (nombre != null && !nombre.trim().isEmpty()) {
            if (providerRepository.existsByNombre(nombre)) {
                throw new DuplicateProviderNameException(nombre);
            }
        }
    }

    @Override
    public String getStrategyName() {
        return "UniqueNameValidation";
    }
}
