package com.gapsi.backend.provider.service;

import com.gapsi.backend.provider.dto.ProviderRequestDto;
import com.gapsi.backend.provider.dto.ProviderResponseDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Patrón de diseño aplicado: Service Layer / Facade Pattern
 *
 * Explicación:
 * El Service Layer actúa como una fachada que encapsula la lógica de negocio
 * de la aplicación. Proporciona una interfaz simplificada para las operaciones
 * complejas que involucran múltiples componentes (repository, mapper, validaciones).
 *
 */
public interface ProviderService {

    /**
     * Obtiene todos los proveedores de forma paginada.
     *
     * @param pageable información de paginación
     * @return página de proveedores
     */
    Page<ProviderResponseDto> getAllProviders(Pageable pageable);

    /**
     * Obtiene un proveedor por su ID.
     *
     * @param id ID del proveedor
     * @return proveedor encontrado
     * @throws com.gapsi.backend.provider.exception.ProviderNotFoundException si no existe
     */
    ProviderResponseDto getProviderById(Long id);

    /**
     * Crea un nuevo proveedor.
     *
     * @param requestDto datos del proveedor
     * @return proveedor creado
     * @throws com.gapsi.backend.provider.exception.DuplicateProviderNameException si el nombre ya existe
     */
    ProviderResponseDto createProvider(ProviderRequestDto requestDto);

    /**
     * Actualiza un proveedor existente.
     *
     * @param id ID del proveedor a actualizar
     * @param requestDto datos actualizados del proveedor
     * @return proveedor actualizado
     * @throws com.gapsi.backend.provider.exception.ProviderNotFoundException si no existe
     * @throws com.gapsi.backend.provider.exception.DuplicateProviderNameException si el nuevo nombre ya existe
     */
    ProviderResponseDto updateProvider(Long id, ProviderRequestDto requestDto);

    /**
     * Elimina un proveedor por su ID.
     *
     * @param id ID del proveedor a eliminar
     * @throws com.gapsi.backend.provider.exception.ProviderNotFoundException si no existe
     */
    void deleteProvider(Long id);
}
