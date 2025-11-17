package com.gapsi.backend.provider.mapper;

import com.gapsi.backend.provider.dto.ProviderRequestDto;
import com.gapsi.backend.provider.dto.ProviderResponseDto;
import com.gapsi.backend.provider.entity.Provider;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests unitarios para ProviderMapper (Factory Method Pattern).
 *
 * Valida que las conversiones entre Entity y DTOs funcionen correctamente.
 */
@DisplayName("Tests Unitarios - ProviderMapper")
class ProviderMapperTest {

    private ProviderMapper providerMapper;

    @BeforeEach
    void setUp() {
        providerMapper = new ProviderMapper();
    }

    @Test
    @DisplayName("Debe crear una entidad Provider desde ProviderRequestDto correctamente")
    void testCreateEntityFromDto_Success() {
        // Arrange
        ProviderRequestDto requestDto = ProviderRequestDto.builder()
                .nombre("Test Provider")
                .razonSocial("Test Provider S.A.")
                .direccion("Test Address 123")
                .taxId("TEST123")
                .telefono("5512345678")
                .email("test@provider.com")
                .build();

        // Act
        Provider provider = providerMapper.createEntityFromDto(requestDto);

        // Assert
        assertNotNull(provider);
        assertNull(provider.getId()); // ID no debe ser asignado por el mapper
        assertEquals("Test Provider", provider.getNombre());
        assertEquals("Test Provider S.A.", provider.getRazonSocial());
        assertEquals("Test Address 123", provider.getDireccion());
        assertEquals("TEST123", provider.getTaxId());
        assertEquals("5512345678", provider.getTelefono());
        assertEquals("test@provider.com", provider.getEmail());
    }

    @Test
    @DisplayName("Debe devolver null cuando el DTO de entrada es null")
    void testCreateEntityFromDto_NullDto() {
        // Act
        Provider provider = providerMapper.createEntityFromDto(null);

        // Assert
        assertNull(provider);
    }

    @Test
    @DisplayName("Debe crear un ProviderResponseDto desde una entidad Provider correctamente")
    void testCreateResponseDtoFromEntity_Success() {
        // Arrange
        Provider provider = Provider.builder()
                .id(1L)
                .nombre("Test Provider")
                .razonSocial("Test Provider S.A.")
                .direccion("Test Address 123")
                .taxId("TEST123")
                .telefono("5512345678")
                .email("test@provider.com")
                .build();

        // Act
        ProviderResponseDto responseDto = providerMapper.createResponseDtoFromEntity(provider);

        // Assert
        assertNotNull(responseDto);
        assertEquals(1L, responseDto.getId());
        assertEquals("Test Provider", responseDto.getNombre());
        assertEquals("Test Provider S.A.", responseDto.getRazonSocial());
        assertEquals("Test Address 123", responseDto.getDireccion());
        assertEquals("TEST123", responseDto.getTaxId());
        assertEquals("5512345678", responseDto.getTelefono());
        assertEquals("test@provider.com", responseDto.getEmail());
    }

    @Test
    @DisplayName("Debe devolver null cuando la entidad es null")
    void testCreateResponseDtoFromEntity_NullEntity() {
        // Act
        ProviderResponseDto responseDto = providerMapper.createResponseDtoFromEntity(null);

        // Assert
        assertNull(responseDto);
    }

    @Test
    @DisplayName("Debe actualizar una entidad Provider desde un DTO correctamente")
    void testUpdateEntityFromDto_Success() {
        // Arrange
        Provider provider = Provider.builder()
                .id(1L)
                .nombre("Old Name")
                .razonSocial("Old Razon Social")
                .direccion("Old Address")
                .taxId("OLD123")
                .telefono("5500000000")
                .email("old@test.com")
                .build();

        ProviderRequestDto requestDto = ProviderRequestDto.builder()
                .nombre("New Name")
                .razonSocial("New Razon Social")
                .direccion("New Address")
                .taxId("NEW123")
                .telefono("5599999999")
                .email("new@test.com")
                .build();

        // Act
        providerMapper.updateEntityFromDto(provider, requestDto);

        // Assert
        assertEquals(1L, provider.getId()); // ID no debe cambiar
        assertEquals("New Name", provider.getNombre());
        assertEquals("New Razon Social", provider.getRazonSocial());
        assertEquals("New Address", provider.getDireccion());
        assertEquals("NEW123", provider.getTaxId());
        assertEquals("5599999999", provider.getTelefono());
        assertEquals("new@test.com", provider.getEmail());
    }

    @Test
    @DisplayName("No debe hacer nada si la entidad o DTO son null en updateEntityFromDto")
    void testUpdateEntityFromDto_NullInputs() {
        // Arrange
        Provider provider = Provider.builder()
                .id(1L)
                .nombre("Test")
                .build();

        // Act & Assert - No debe lanzar excepción
        assertDoesNotThrow(() -> {
            providerMapper.updateEntityFromDto(null, new ProviderRequestDto());
            providerMapper.updateEntityFromDto(provider, null);
            providerMapper.updateEntityFromDto(null, null);
        });
    }
}
