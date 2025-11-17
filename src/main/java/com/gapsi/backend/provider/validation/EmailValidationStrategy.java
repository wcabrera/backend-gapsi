package com.gapsi.backend.provider.validation;

import com.gapsi.backend.provider.dto.ProviderRequestDto;
import org.springframework.stereotype.Component;

import java.util.regex.Pattern;

/**
 * Patrón de diseño aplicado: Strategy Pattern (Implementación concreta)
 *
 * Estrategia de validación para emails.
 * Valida que el email tenga un formato válido si está presente.
 */
@Component
public class EmailValidationStrategy implements ValidationStrategy {

    private static final Pattern EMAIL_PATTERN = Pattern.compile(
            "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$"
    );

    @Override
    public void validate(ProviderRequestDto provider) {
        String email = provider.getEmail();

        if (email != null && !email.trim().isEmpty()) {
            if (!EMAIL_PATTERN.matcher(email).matches()) {
                throw new IllegalArgumentException(
                        "El formato del email es inválido: " + email
                );
            }
        }
    }

    @Override
    public String getStrategyName() {
        return "EmailValidation";
    }
}
