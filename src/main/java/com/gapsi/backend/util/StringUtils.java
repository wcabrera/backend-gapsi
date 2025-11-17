package com.gapsi.backend.util;

/**
 * Patrón de diseño aplicado: Singleton Pattern (Eager Initialization)
 *
 * Explicación:
 * El patrón Singleton asegura que una clase tenga solo una instancia
 * y proporciona un punto de acceso global a ella.
 *
 */
public class StringUtils {

    // Eager initialization: la instancia se crea al cargar la clase
    private static final StringUtils INSTANCE = new StringUtils();

    // Constructor privado para prevenir instanciación externa
    private StringUtils() {
        if (INSTANCE != null) {
            throw new IllegalStateException("StringUtils ya ha sido instanciado");
        }
    }

    /**
     * Obtiene la única instancia de StringUtils.
     *
     * @return la instancia singleton
     */
    public static StringUtils getInstance() {
        return INSTANCE;
    }

    /**
     * Normaliza un String eliminando espacios extras y convirtiéndolo a mayúsculas.
     *
     * @param input cadena a normalizar
     * @return cadena normalizada
     */
    public String normalize(String input) {
        if (input == null) {
            return null;
        }
        return input.trim().toUpperCase().replaceAll("\\s+", " ");
    }

    /**
     * Verifica si una cadena es nula o vacía (después de trim).
     *
     * @param str cadena a verificar
     * @return true si es nula o vacía, false en caso contrario
     */
    public boolean isNullOrEmpty(String str) {
        return str == null || str.trim().isEmpty();
    }

    /**
     * Capitaliza la primera letra de cada palabra.
     *
     * @param input cadena a capitalizar
     * @return cadena capitalizada
     */
    public String capitalizeWords(String input) {
        if (isNullOrEmpty(input)) {
            return input;
        }

        String[] words = input.trim().split("\\s+");
        StringBuilder result = new StringBuilder();

        for (String word : words) {
            if (!word.isEmpty()) {
                result.append(Character.toUpperCase(word.charAt(0)))
                        .append(word.substring(1).toLowerCase())
                        .append(" ");
            }
        }

        return result.toString().trim();
    }

    /**
     * Sanitiza una cadena para prevenir problemas de seguridad.
     *
     * @param input cadena a sanitizar
     * @return cadena sanitizada
     */
    public String sanitize(String input) {
        if (input == null) {
            return null;
        }
        // Remover caracteres especiales potencialmente peligrosos
        return input.replaceAll("[<>\"'%;()&+]", "");
    }
}
