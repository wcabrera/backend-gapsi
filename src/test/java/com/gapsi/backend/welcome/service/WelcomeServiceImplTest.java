package com.gapsi.backend.welcome.service;

import com.gapsi.backend.welcome.dto.WelcomeResponseDto;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests unitarios para WelcomeServiceImpl.
 *
 * Valida que el servicio de bienvenida retorne el mensaje correcto.
 * Aplica principios de Clean Code en los tests:
 * - Nombres descriptivos
 * - Patron AAA (Arrange-Act-Assert)
 * - Tests independientes y enfocados
 */
@DisplayName("Tests Unitarios - WelcomeService")
class WelcomeServiceImplTest {

    private WelcomeService welcomeService;

    @BeforeEach
    void setUp() {
        welcomeService = new WelcomeServiceImpl();
    }

    @Test
    @DisplayName("Debe retornar el mensaje de bienvenida correcto")
    void testGetWelcomeMessage_ReturnsCorrectMessage() {
        // Act
        WelcomeResponseDto response = welcomeService.getWelcomeMessage();

        // Assert
        assertNotNull(response, "La respuesta no debe ser null");
        assertNotNull(response.getMensaje(), "El mensaje no debe ser null");
        assertEquals("Bienvenido Candidato 01", response.getMensaje(),
                "El mensaje debe ser 'Bienvenido Candidato 01'");
    }

    @Test
    @DisplayName("Debe retornar un DTO construido correctamente")
    void testGetWelcomeMessage_ReturnsValidDto() {
        // Act
        WelcomeResponseDto response = welcomeService.getWelcomeMessage();

        // Assert
        assertNotNull(response, "El DTO no debe ser null");
        assertTrue(response.getMensaje().length() > 0,
                "El mensaje no debe estar vacio");
    }

    @Test
    @DisplayName("Debe retornar el mismo mensaje en multiples llamadas")
    void testGetWelcomeMessage_ConsistentResults() {
        // Act
        WelcomeResponseDto response1 = welcomeService.getWelcomeMessage();
        WelcomeResponseDto response2 = welcomeService.getWelcomeMessage();

        // Assert
        assertEquals(response1.getMensaje(), response2.getMensaje(),
                "El mensaje debe ser consistente en multiples llamadas");
    }
}
