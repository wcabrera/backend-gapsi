package com.gapsi.backend.provider.validation;

import com.gapsi.backend.provider.dto.ProviderRequestDto;
import com.gapsi.backend.provider.exception.DuplicateProviderNameException;
import com.gapsi.backend.provider.repository.ProviderRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

/**
 * Tests unitarios para las estrategias de validación (Strategy Pattern).
 *
 * Valida que cada estrategia funcione correctamente de forma aislada.
 */
@ExtendWith(MockitoExtension.class)
@DisplayName("Tests Unitarios - Validation Strategies")
class ValidationStrategiesTest {

    @Mock
    private ProviderRepository providerRepository;

    private EmailValidationStrategy emailValidationStrategy;
    private UniqueNameValidationStrategy uniqueNameValidationStrategy;
    private PhoneValidationStrategy phoneValidationStrategy;

    @BeforeEach
    void setUp() {
        emailValidationStrategy = new EmailValidationStrategy();
        uniqueNameValidationStrategy = new UniqueNameValidationStrategy(providerRepository);
        phoneValidationStrategy = new PhoneValidationStrategy();
    }

    // ==================== EmailValidationStrategy Tests ====================

    @Test
    @DisplayName("EmailValidationStrategy - Debe validar email correcto")
    void testEmailValidation_ValidEmail() {
        // Arrange
        ProviderRequestDto dto = ProviderRequestDto.builder()
                .nombre("Test")
                .email("test@example.com")
                .build();

        // Act & Assert
        assertDoesNotThrow(() -> emailValidationStrategy.validate(dto));
    }

    @Test
    @DisplayName("EmailValidationStrategy - Debe lanzar excepción con email inválido")
    void testEmailValidation_InvalidEmail() {
        // Arrange
        ProviderRequestDto dto = ProviderRequestDto.builder()
                .nombre("Test")
                .email("invalid-email")
                .build();

        // Act & Assert
        assertThrows(IllegalArgumentException.class, () -> {
            emailValidationStrategy.validate(dto);
        });
    }

    @Test
    @DisplayName("EmailValidationStrategy - Debe permitir email vacío o null")
    void testEmailValidation_EmptyEmail() {
        // Arrange
        ProviderRequestDto dtoNull = ProviderRequestDto.builder()
                .nombre("Test")
                .email(null)
                .build();

        ProviderRequestDto dtoEmpty = ProviderRequestDto.builder()
                .nombre("Test")
                .email("")
                .build();

        // Act & Assert
        assertDoesNotThrow(() -> emailValidationStrategy.validate(dtoNull));
        assertDoesNotThrow(() -> emailValidationStrategy.validate(dtoEmpty));
    }

    @Test
    @DisplayName("EmailValidationStrategy - Debe devolver el nombre correcto de la estrategia")
    void testEmailValidation_StrategyName() {
        // Act
        String strategyName = emailValidationStrategy.getStrategyName();

        // Assert
        assertEquals("EmailValidation", strategyName);
    }

    // ==================== UniqueNameValidationStrategy Tests ====================

    @Test
    @DisplayName("UniqueNameValidationStrategy - Debe validar nombre único")
    void testUniqueNameValidation_UniqueName() {
        // Arrange
        ProviderRequestDto dto = ProviderRequestDto.builder()
                .nombre("Unique Name")
                .build();

        when(providerRepository.existsByNombre("Unique Name")).thenReturn(false);

        // Act & Assert
        assertDoesNotThrow(() -> uniqueNameValidationStrategy.validate(dto));
    }

    @Test
    @DisplayName("UniqueNameValidationStrategy - Debe lanzar excepción con nombre duplicado")
    void testUniqueNameValidation_DuplicateName() {
        // Arrange
        ProviderRequestDto dto = ProviderRequestDto.builder()
                .nombre("Duplicate Name")
                .build();

        when(providerRepository.existsByNombre("Duplicate Name")).thenReturn(true);

        // Act & Assert
        assertThrows(DuplicateProviderNameException.class, () -> {
            uniqueNameValidationStrategy.validate(dto);
        });
    }

    @Test
    @DisplayName("UniqueNameValidationStrategy - Debe permitir nombre vacío o null")
    void testUniqueNameValidation_EmptyName() {
        // Arrange
        ProviderRequestDto dtoNull = ProviderRequestDto.builder()
                .nombre(null)
                .build();

        ProviderRequestDto dtoEmpty = ProviderRequestDto.builder()
                .nombre("")
                .build();

        // Act & Assert
        assertDoesNotThrow(() -> uniqueNameValidationStrategy.validate(dtoNull));
        assertDoesNotThrow(() -> uniqueNameValidationStrategy.validate(dtoEmpty));
    }

    @Test
    @DisplayName("UniqueNameValidationStrategy - Debe devolver el nombre correcto de la estrategia")
    void testUniqueNameValidation_StrategyName() {
        // Act
        String strategyName = uniqueNameValidationStrategy.getStrategyName();

        // Assert
        assertEquals("UniqueNameValidation", strategyName);
    }

    // ==================== PhoneValidationStrategy Tests ====================

    @Test
    @DisplayName("PhoneValidationStrategy - Debe validar teléfono correcto")
    void testPhoneValidation_ValidPhone() {
        // Arrange
        ProviderRequestDto dto1 = ProviderRequestDto.builder()
                .nombre("Test")
                .telefono("5512345678")
                .build();

        ProviderRequestDto dto2 = ProviderRequestDto.builder()
                .nombre("Test")
                .telefono("+52 55 1234 5678")
                .build();

        ProviderRequestDto dto3 = ProviderRequestDto.builder()
                .nombre("Test")
                .telefono("55-1234-5678")
                .build();

        // Act & Assert
        assertDoesNotThrow(() -> phoneValidationStrategy.validate(dto1));
        assertDoesNotThrow(() -> phoneValidationStrategy.validate(dto2));
        assertDoesNotThrow(() -> phoneValidationStrategy.validate(dto3));
    }

    @Test
    @DisplayName("PhoneValidationStrategy - Debe lanzar excepción con teléfono inválido")
    void testPhoneValidation_InvalidPhone() {
        // Arrange
        ProviderRequestDto dto = ProviderRequestDto.builder()
                .nombre("Test")
                .telefono("abc123")
                .build();

        // Act & Assert
        assertThrows(IllegalArgumentException.class, () -> {
            phoneValidationStrategy.validate(dto);
        });
    }

    @Test
    @DisplayName("PhoneValidationStrategy - Debe permitir teléfono vacío o null")
    void testPhoneValidation_EmptyPhone() {
        // Arrange
        ProviderRequestDto dtoNull = ProviderRequestDto.builder()
                .nombre("Test")
                .telefono(null)
                .build();

        ProviderRequestDto dtoEmpty = ProviderRequestDto.builder()
                .nombre("Test")
                .telefono("")
                .build();

        // Act & Assert
        assertDoesNotThrow(() -> phoneValidationStrategy.validate(dtoNull));
        assertDoesNotThrow(() -> phoneValidationStrategy.validate(dtoEmpty));
    }

    @Test
    @DisplayName("PhoneValidationStrategy - Debe devolver el nombre correcto de la estrategia")
    void testPhoneValidation_StrategyName() {
        // Act
        String strategyName = phoneValidationStrategy.getStrategyName();

        // Assert
        assertEquals("PhoneValidation", strategyName);
    }
}
