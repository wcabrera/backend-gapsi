package com.gapsi.backend.provider.repository;

import com.gapsi.backend.provider.entity.Provider;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Patrón de diseño aplicado: Repository Pattern
 *
 * Explicación:
 * El patrón Repository abstrae el acceso a datos y proporciona una interfaz
 * limpia para las operaciones CRUD. Spring Data JPA implementa automáticamente
 * este patrón, eliminando la necesidad de escribir código boilerplate.
 */
@Repository
public interface ProviderRepository extends JpaRepository<Provider, Long> {

    /**
     * Verifica si existe un proveedor con el nombre especificado.
     *
     * @param nombre el nombre a verificar
     * @return true si existe, false en caso contrario
     */
    boolean existsByNombre(String nombre);

    /**
     * Busca un proveedor por nombre.
     *
     * @param nombre el nombre del proveedor
     * @return Optional con el proveedor si existe, Optional.empty() si no
     */
    Optional<Provider> findByNombre(String nombre);
}
