package com.gapsi.backend.provider.exception;

/**
 * Excepción personalizada para cuando se intenta crear un proveedor
 * con un nombre que ya existe.
 *
 * Esta excepción facilita la validación de reglas de negocio específicas
 * y proporciona mensajes claros al usuario sobre qué salió mal.
 */
public class DuplicateProviderNameException extends RuntimeException {

    public DuplicateProviderNameException(String nombre) {
        super("Ya existe un proveedor con el nombre: " + nombre);
    }

    public DuplicateProviderNameException(String message, Throwable cause) {
        super(message, cause);
    }
}
