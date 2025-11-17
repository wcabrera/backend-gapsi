package com.gapsi.backend.provider.validation;

import com.gapsi.backend.provider.dto.ProviderRequestDto;
import org.springframework.stereotype.Component;

import java.util.regex.Pattern;

/**
 * Patrón de diseño aplicado: Strategy Pattern (Implementación concreta)
 *
 * Estrategia de validación para números de teléfono.
 * Valida el formato del teléfono si está presente.
 */
@Component
public class PhoneValidationStrategy implements ValidationStrategy {

    // Acepta formatos: +52 55 1234 5678, 5512345678, (55)1234-5678, etc.
    private static final Pattern PHONE_PATTERN = Pattern.compile(
            "^[+]?[0-9]{1,4}?[-.\\s]?\\(?[0-9]{1,3}\\)?[-.\\s]?[0-9]{1,4}[-.\\s]?[0-9]{1,4}[-.\\s]?[0-9]{1,9}$"
    );

    @Override
    public void validate(ProviderRequestDto provider) {
        String telefono = provider.getTelefono();

        if (telefono != null && !telefono.trim().isEmpty()) {
            if (!PHONE_PATTERN.matcher(telefono).matches()) {
                throw new IllegalArgumentException(
                        "El formato del teléfono es inválido: " + telefono
                );
            }
        }
    }

    @Override
    public String getStrategyName() {
        return "PhoneValidation";
    }
}
