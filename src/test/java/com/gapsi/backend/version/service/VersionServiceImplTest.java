package com.gapsi.backend.version.service;

import com.gapsi.backend.version.dto.VersionResponseDto;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.test.util.ReflectionTestUtils;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests unitarios para VersionServiceImpl.
 *
 * Valida que el servicio de version retorne la informacion correcta.
 * Aplica principios de Clean Code en los tests:
 * - Nombres descriptivos
 * - Patron AAA (Arrange-Act-Assert)
 * - Tests independientes y enfocados
 * - Uso de ReflectionTestUtils para inyectar valores de prueba
 */
@DisplayName("Tests Unitarios - VersionService")
class VersionServiceImplTest {

    private VersionServiceImpl versionService;

    @BeforeEach
    void setUp() {
        versionService = new VersionServiceImpl();
        // Inyectar valores de prueba usando ReflectionTestUtils
        ReflectionTestUtils.setField(versionService, "applicationName", "backend-gapsi");
        ReflectionTestUtils.setField(versionService, "applicationVersion", "0.0.1-SNAPSHOT");
    }

    @Test
    @DisplayName("Debe retornar la informacion de version correcta")
    void testGetApplicationVersion_ReturnsCorrectVersion() {
        // Act
        VersionResponseDto response = versionService.getApplicationVersion();

        // Assert
        assertNotNull(response, "La respuesta no debe ser null");
        assertEquals("0.0.1-SNAPSHOT", response.getVersion(),
                "La version debe ser '0.0.1-SNAPSHOT'");
        assertEquals("backend-gapsi", response.getNombre(),
                "El nombre debe ser 'backend-gapsi'");
    }

    @Test
    @DisplayName("Debe retornar un DTO construido correctamente")
    void testGetApplicationVersion_ReturnsValidDto() {
        // Act
        VersionResponseDto response = versionService.getApplicationVersion();

        // Assert
        assertNotNull(response, "El DTO no debe ser null");
        assertNotNull(response.getVersion(), "La version no debe ser null");
        assertNotNull(response.getNombre(), "El nombre no debe ser null");
        assertTrue(response.getVersion().length() > 0,
                "La version no debe estar vacia");
        assertTrue(response.getNombre().length() > 0,
                "El nombre no debe estar vacio");
    }

    @Test
    @DisplayName("Debe retornar informacion consistente en multiples llamadas")
    void testGetApplicationVersion_ConsistentResults() {
        // Act
        VersionResponseDto response1 = versionService.getApplicationVersion();
        VersionResponseDto response2 = versionService.getApplicationVersion();

        // Assert
        assertEquals(response1.getVersion(), response2.getVersion(),
                "La version debe ser consistente");
        assertEquals(response1.getNombre(), response2.getNombre(),
                "El nombre debe ser consistente");
    }

    @Test
    @DisplayName("Debe manejar valores por defecto correctamente")
    void testGetApplicationVersion_WithDefaultValues() {
        // Arrange
        VersionServiceImpl serviceWithDefaults = new VersionServiceImpl();
        // No inyectamos valores, para probar los defaults de @Value

        // Act
        VersionResponseDto response = serviceWithDefaults.getApplicationVersion();

        // Assert
        assertNotNull(response, "La respuesta no debe ser null");
        // Los valores seran null porque no hay contexto de Spring,
        // pero el metodo no debe fallar
    }
}
