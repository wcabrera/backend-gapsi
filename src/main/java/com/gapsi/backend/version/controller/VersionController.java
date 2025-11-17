package com.gapsi.backend.version.controller;

import com.gapsi.backend.version.dto.VersionResponseDto;
import com.gapsi.backend.version.service.VersionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Patron de diseno aplicado: Controller Pattern (MVC)
 *
 * Controlador REST para el endpoint de version.
 */
@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class VersionController {

    private final VersionService versionService;

    /**
     * Endpoint GET para obtener la version de la aplicacion.
     * Ruta: GET /api/version
     *
     * @return ResponseEntity con la informacion de version
     */
    @GetMapping("/version")
    public ResponseEntity<VersionResponseDto> getApplicationVersion() {
        VersionResponseDto response = versionService.getApplicationVersion();
        return ResponseEntity.ok(response);
    }
}
