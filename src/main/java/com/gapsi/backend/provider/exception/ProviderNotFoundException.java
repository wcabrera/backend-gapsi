package com.gapsi.backend.provider.exception;

/**
 * Excepción personalizada para cuando no se encuentra un proveedor.
 *
 */
public class ProviderNotFoundException extends RuntimeException {

    public ProviderNotFoundException(Long id) {
        super("No se encontró el proveedor con ID: " + id);
    }

    public ProviderNotFoundException(String message) {
        super(message);
    }
}
