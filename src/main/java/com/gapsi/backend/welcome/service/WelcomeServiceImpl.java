package com.gapsi.backend.welcome.service;

import com.gapsi.backend.welcome.dto.WelcomeResponseDto;
import org.springframework.stereotype.Service;

/**
 * Patron de diseno aplicado: Service Layer Pattern
 *
 * Implementacion del servicio de bienvenida.
 */
@Service
public class WelcomeServiceImpl implements WelcomeService {

    private static final String WELCOME_MESSAGE = "Bienvenido Candidato 01";

    /**
     * Retorna el mensaje de bienvenida.
     * Usa una constante para evitar magic strings y facilitar mantenimiento.
     *
     * @return WelcomeResponseDto con el mensaje de bienvenida
     */
    @Override
    public WelcomeResponseDto getWelcomeMessage() {
        return WelcomeResponseDto.builder()
                .mensaje(WELCOME_MESSAGE)
                .build();
    }
}
