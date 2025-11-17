package com.gapsi.backend.version.service;

import com.gapsi.backend.version.dto.VersionResponseDto;

/**
 * Patron de diseno aplicado: Service Layer Pattern
 *
 * Interface que define el contrato para el servicio de version.
 * Siguiendo el principio de Segregacion de Interfaces (ISP) de SOLID.
 */
public interface VersionService {

    /**
     * Obtiene la informacion de version de la aplicacion.
     *
     * @return VersionResponseDto conteniendo la version y nombre de la aplicacion
     */
    VersionResponseDto getApplicationVersion();
}
