package com.gapsi.backend.util;

import java.util.regex.Pattern;

/**
 * Patrón de diseño aplicado: Singleton Pattern (Eager Initialization)
 *
 * Explicación:
 * Similar a StringUtils, esta clase utilitaria sigue el patrón Singleton
 * para proporcionar métodos de validación reutilizables en toda la aplicación.
 *
 */
public class ValidationUtils {

    private static final ValidationUtils INSTANCE = new ValidationUtils();

    private static final Pattern EMAIL_PATTERN = Pattern.compile(
            "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$"
    );

    private static final Pattern PHONE_PATTERN = Pattern.compile(
            "^[+]?[0-9]{1,4}?[-.\\s]?[(]?[0-9]{1,3}[)]?[-.\\s]?[0-9]{1,4}[-.\\s]?[0-9]{1,4}[-.\\s]?[0-9]{1,9}$"
    );

    private ValidationUtils() {
        if (INSTANCE != null) {
            throw new IllegalStateException("ValidationUtils ya ha sido instanciado");
        }
    }

    public static ValidationUtils getInstance() {
        return INSTANCE;
    }

    /**
     * Valida el formato de un email.
     *
     * @param email email a validar
     * @return true si es válido, false en caso contrario
     */
    public boolean isValidEmail(String email) {
        if (email == null || email.trim().isEmpty()) {
            return false;
        }
        return EMAIL_PATTERN.matcher(email).matches();
    }

    /**
     * Valida el formato de un teléfono.
     *
     * @param phone teléfono a validar
     * @return true si es válido, false en caso contrario
     */
    public boolean isValidPhone(String phone) {
        if (phone == null || phone.trim().isEmpty()) {
            return false;
        }
        return PHONE_PATTERN.matcher(phone).matches();
    }

    /**
     * Valida que una cadena tenga una longitud mínima.
     *
     * @param str cadena a validar
     * @param minLength longitud mínima
     * @return true si cumple, false en caso contrario
     */
    public boolean hasMinLength(String str, int minLength) {
        return str != null && str.trim().length() >= minLength;
    }

    /**
     * Valida que una cadena no exceda una longitud máxima.
     *
     * @param str cadena a validar
     * @param maxLength longitud máxima
     * @return true si cumple, false en caso contrario
     */
    public boolean hasMaxLength(String str, int maxLength) {
        return str == null || str.length() <= maxLength;
    }
}
