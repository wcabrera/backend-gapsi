package com.gapsi.backend.welcome.controller;

import com.gapsi.backend.welcome.dto.WelcomeResponseDto;
import com.gapsi.backend.welcome.service.WelcomeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Patron de diseno aplicado: Controller Pattern (MVC)
 *
 * Controlador REST para el endpoint de bienvenida.
 */
@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class WelcomeController {

    private final WelcomeService welcomeService;

    /**
     * Endpoint GET para obtener el mensaje de bienvenida.
     * Ruta: GET /api/welcome
     *
     * @return ResponseEntity con el mensaje de bienvenida
     */
    @GetMapping("/welcome")
    public ResponseEntity<WelcomeResponseDto> getWelcomeMessage() {
        WelcomeResponseDto response = welcomeService.getWelcomeMessage();
        return ResponseEntity.ok(response);
    }
}
