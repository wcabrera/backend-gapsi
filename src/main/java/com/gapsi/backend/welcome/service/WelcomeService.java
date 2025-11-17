package com.gapsi.backend.welcome.service;

import com.gapsi.backend.welcome.dto.WelcomeResponseDto;

/**
 * Patron de diseno aplicado: Service Layer Pattern
 *
 * Interface que define el contrato para el servicio de bienvenida.
 * Siguiendo el principio de Segregacion de Interfaces (ISP) de SOLID.
 */
public interface WelcomeService {

    /**
     * Obtiene el mensaje de bienvenida para mostrar en la pantalla principal.
     *
     * @return WelcomeResponseDto conteniendo el mensaje de bienvenida
     */
    WelcomeResponseDto getWelcomeMessage();
}
