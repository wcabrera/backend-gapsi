package com.gapsi.backend.provider.service;

import com.gapsi.backend.provider.dto.ProviderRequestDto;
import com.gapsi.backend.provider.dto.ProviderResponseDto;
import com.gapsi.backend.provider.entity.Provider;
import com.gapsi.backend.provider.exception.DuplicateProviderNameException;
import com.gapsi.backend.provider.exception.ProviderNotFoundException;
import com.gapsi.backend.provider.mapper.ProviderMapper;
import com.gapsi.backend.provider.repository.ProviderRepository;
import com.gapsi.backend.provider.validation.ValidationStrategy;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

/**
 * Tests unitarios para ProviderServiceImpl.
 *
 * Utiliza Mockito para mockear dependencias y aislar la lógica del servicio.
 * Sigue el patrón AAA: Arrange, Act, Assert
 */
@ExtendWith(MockitoExtension.class)
@DisplayName("Tests Unitarios - ProviderServiceImpl")
class ProviderServiceImplTest {

    @Mock
    private ProviderRepository providerRepository;

    @Mock
    private ProviderMapper providerMapper;

    @Mock
    private ValidationStrategy validationStrategy;

    @InjectMocks
    private ProviderServiceImpl providerService;

    private Provider provider;
    private ProviderRequestDto requestDto;
    private ProviderResponseDto responseDto;

    @BeforeEach
    void setUp() {
        // Arrange: Configurar datos de prueba
        provider = Provider.builder()
                .id(1L)
                .nombre("Test Provider")
                .razonSocial("Test Provider S.A.")
                .direccion("Test Address 123")
                .taxId("TEST123")
                .telefono("5512345678")
                .email("test@provider.com")
                .build();

        requestDto = ProviderRequestDto.builder()
                .nombre("Test Provider")
                .razonSocial("Test Provider S.A.")
                .direccion("Test Address 123")
                .taxId("TEST123")
                .telefono("5512345678")
                .email("test@provider.com")
                .build();

        responseDto = ProviderResponseDto.builder()
                .id(1L)
                .nombre("Test Provider")
                .razonSocial("Test Provider S.A.")
                .direccion("Test Address 123")
                .taxId("TEST123")
                .telefono("5512345678")
                .email("test@provider.com")
                .build();

        // Configurar lista de estrategias de validación
        providerService = new ProviderServiceImpl(
                providerRepository,
                providerMapper,
                List.of(validationStrategy)
        );
    }

    @Test
    @DisplayName("Debe obtener todos los proveedores paginados correctamente")
    void testGetAllProviders_Success() {
        // Arrange
        Pageable pageable = PageRequest.of(0, 10);
        Page<Provider> providerPage = new PageImpl<>(List.of(provider));

        when(providerRepository.findAll(pageable)).thenReturn(providerPage);
        when(providerMapper.createResponseDtoFromEntity(provider)).thenReturn(responseDto);

        // Act
        Page<ProviderResponseDto> result = providerService.getAllProviders(pageable);

        // Assert
        assertNotNull(result);
        assertEquals(1, result.getTotalElements());
        assertEquals("Test Provider", result.getContent().get(0).getNombre());

        verify(providerRepository, times(1)).findAll(pageable);
        verify(providerMapper, times(1)).createResponseDtoFromEntity(provider);
    }

    @Test
    @DisplayName("Debe obtener un proveedor por ID correctamente")
    void testGetProviderById_Success() {
        // Arrange
        when(providerRepository.findById(1L)).thenReturn(Optional.of(provider));
        when(providerMapper.createResponseDtoFromEntity(provider)).thenReturn(responseDto);

        // Act
        ProviderResponseDto result = providerService.getProviderById(1L);

        // Assert
        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals("Test Provider", result.getNombre());

        verify(providerRepository, times(1)).findById(1L);
        verify(providerMapper, times(1)).createResponseDtoFromEntity(provider);
    }

    @Test
    @DisplayName("Debe lanzar ProviderNotFoundException cuando el proveedor no existe")
    void testGetProviderById_NotFound() {
        // Arrange
        when(providerRepository.findById(999L)).thenReturn(Optional.empty());

        // Act & Assert
        assertThrows(ProviderNotFoundException.class, () -> {
            providerService.getProviderById(999L);
        });

        verify(providerRepository, times(1)).findById(999L);
        verify(providerMapper, never()).createResponseDtoFromEntity(any());
    }

    @Test
    @DisplayName("Debe crear un proveedor correctamente")
    void testCreateProvider_Success() {
        // Arrange
        when(providerMapper.createEntityFromDto(requestDto)).thenReturn(provider);
        when(providerRepository.save(provider)).thenReturn(provider);
        when(providerMapper.createResponseDtoFromEntity(provider)).thenReturn(responseDto);
        doNothing().when(validationStrategy).validate(requestDto);

        // Act
        ProviderResponseDto result = providerService.createProvider(requestDto);

        // Assert
        assertNotNull(result);
        assertEquals("Test Provider", result.getNombre());

        verify(validationStrategy, times(1)).validate(requestDto);
        verify(providerMapper, times(1)).createEntityFromDto(requestDto);
        verify(providerRepository, times(1)).save(provider);
        verify(providerMapper, times(1)).createResponseDtoFromEntity(provider);
    }

    @Test
    @DisplayName("Debe lanzar DuplicateProviderNameException cuando el nombre ya existe")
    void testCreateProvider_DuplicateName() {
        // Arrange
        doThrow(new DuplicateProviderNameException("Test Provider"))
                .when(validationStrategy)
                .validate(requestDto);

        // Act & Assert
        assertThrows(DuplicateProviderNameException.class, () -> {
            providerService.createProvider(requestDto);
        });

        verify(validationStrategy, times(1)).validate(requestDto);
        verify(providerMapper, never()).createEntityFromDto(any());
        verify(providerRepository, never()).save(any());
    }

    @Test
    @DisplayName("Debe eliminar un proveedor correctamente")
    void testDeleteProvider_Success() {
        // Arrange
        when(providerRepository.existsById(1L)).thenReturn(true);
        doNothing().when(providerRepository).deleteById(1L);

        // Act
        assertDoesNotThrow(() -> providerService.deleteProvider(1L));

        // Assert
        verify(providerRepository, times(1)).existsById(1L);
        verify(providerRepository, times(1)).deleteById(1L);
    }

    @Test
    @DisplayName("Debe lanzar ProviderNotFoundException al eliminar un proveedor inexistente")
    void testDeleteProvider_NotFound() {
        // Arrange
        when(providerRepository.existsById(999L)).thenReturn(false);

        // Act & Assert
        assertThrows(ProviderNotFoundException.class, () -> {
            providerService.deleteProvider(999L);
        });

        verify(providerRepository, times(1)).existsById(999L);
        verify(providerRepository, never()).deleteById(any());
    }
}
