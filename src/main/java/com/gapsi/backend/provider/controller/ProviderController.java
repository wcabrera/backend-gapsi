package com.gapsi.backend.provider.controller;

import com.gapsi.backend.provider.dto.ProviderRequestDto;
import com.gapsi.backend.provider.dto.ProviderResponseDto;
import com.gapsi.backend.provider.service.ProviderService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * Controlador REST para el mantenimiento de proveedores.
 *
 */
@RestController
@RequestMapping("/providers")
public class ProviderController {

    private static final Logger logger = LoggerFactory.getLogger(ProviderController.class);

    private final ProviderService providerService;

    public ProviderController(ProviderService providerService) {
        this.providerService = providerService;
    }

    /**
     * GET /providers?page=0&size=10
     * Obtiene una lista paginada de proveedores.
     *
     * @param page número de página (default: 0)
     * @param size tamaño de página (default: 10)
     * @return página de proveedores
     */
    @GetMapping
    public ResponseEntity<Page<ProviderResponseDto>> getAllProviders(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        logger.info("GET /providers - page: {}, size: {}", page, size);

        Pageable pageable = PageRequest.of(page, size);
        Page<ProviderResponseDto> providers = providerService.getAllProviders(pageable);

        return ResponseEntity.ok(providers);
    }

    /**
     * GET /providers/{id}
     * Obtiene un proveedor por su ID.
     *
     * @param id ID del proveedor
     * @return proveedor encontrado
     */
    @GetMapping("/{id}")
    public ResponseEntity<ProviderResponseDto> getProviderById(@PathVariable Long id) {
        logger.info("GET /providers/{}", id);

        ProviderResponseDto provider = providerService.getProviderById(id);

        return ResponseEntity.ok(provider);
    }

    /**
     * POST /providers
     * Crea un nuevo proveedor.
     *
     * @param requestDto datos del proveedor (validados automáticamente)
     * @return proveedor creado con código 201 CREATED
     */
    @PostMapping
    public ResponseEntity<ProviderResponseDto> createProvider(
            @Valid @RequestBody ProviderRequestDto requestDto
    ) {
        logger.info("POST /providers - nombre: {}", requestDto.getNombre());

        ProviderResponseDto createdProvider = providerService.createProvider(requestDto);

        return ResponseEntity.status(HttpStatus.CREATED).body(createdProvider);
    }

    /**
     * PUT /providers/{id}
     * Actualiza un proveedor existente.
     *
     * @param id ID del proveedor a actualizar
     * @param requestDto datos actualizados del proveedor (validados automáticamente)
     * @return proveedor actualizado con código 200 OK
     */
    @PutMapping("/{id}")
    public ResponseEntity<ProviderResponseDto> updateProvider(
            @PathVariable Long id,
            @Valid @RequestBody ProviderRequestDto requestDto
    ) {
        logger.info("PUT /providers/{} - nombre: {}", id, requestDto.getNombre());

        ProviderResponseDto updatedProvider = providerService.updateProvider(id, requestDto);

        return ResponseEntity.ok(updatedProvider);
    }

    /**
     * DELETE /providers/{id}
     * Elimina un proveedor por su ID.
     *
     * @param id ID del proveedor a eliminar
     * @return respuesta vacía con código 204 NO CONTENT
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProvider(@PathVariable Long id) {
        logger.info("DELETE /providers/{}", id);

        providerService.deleteProvider(id);

        return ResponseEntity.noContent().build();
    }
}
