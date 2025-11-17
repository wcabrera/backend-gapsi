package com.gapsi.backend.version.service;

import com.gapsi.backend.version.dto.VersionResponseDto;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

/**
 * Patron de diseno aplicado: Service Layer Pattern
 *
 * Implementacion del servicio de version.
 */
@Service
public class VersionServiceImpl implements VersionService {

    @Value("${spring.application.name:backend-gapsi}")
    private String applicationName;

    @Value("${application.version:0.0.1-SNAPSHOT}")
    private String applicationVersion;

    /**
     * Retorna la informacion de version de la aplicacion.
     * Lee los valores desde application.yml usando @Value para evitar hardcoding.
     *
     * @return VersionResponseDto con la version y nombre de la aplicacion
     */
    @Override
    public VersionResponseDto getApplicationVersion() {
        return VersionResponseDto.builder()
                .version(applicationVersion)
                .nombre(applicationName)
                .build();
    }
}
