package com.gapsi.backend.provider.service;

import com.gapsi.backend.provider.dto.ProviderRequestDto;
import com.gapsi.backend.provider.dto.ProviderResponseDto;
import com.gapsi.backend.provider.entity.Provider;
import com.gapsi.backend.provider.exception.ProviderNotFoundException;
import com.gapsi.backend.provider.mapper.ProviderMapper;
import com.gapsi.backend.provider.repository.ProviderRepository;
import com.gapsi.backend.provider.validation.ValidationStrategy;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Patrón de diseño aplicado: Service Layer / Facade Pattern (Implementación)
 *
 * Explicación:
 * Esta clase implementa el Service Layer, actuando como una fachada que coordina
 * las operaciones entre múltiples componentes: Repository, Mapper y Validaciones.
 *
 */
@Service
@Transactional
public class ProviderServiceImpl implements ProviderService {

    private static final Logger logger = LoggerFactory.getLogger(ProviderServiceImpl.class);

    private final ProviderRepository providerRepository;
    private final ProviderMapper providerMapper;
    private final List<ValidationStrategy> validationStrategies;

    public ProviderServiceImpl(
            ProviderRepository providerRepository,
            ProviderMapper providerMapper,
            List<ValidationStrategy> validationStrategies
    ) {
        this.providerRepository = providerRepository;
        this.providerMapper = providerMapper;
        this.validationStrategies = validationStrategies;
    }

    @Override
    @Transactional(readOnly = true)
    public Page<ProviderResponseDto> getAllProviders(Pageable pageable) {
        logger.debug("Obteniendo proveedores paginados: page={}, size={}",
                pageable.getPageNumber(), pageable.getPageSize());

        Page<Provider> providersPage = providerRepository.findAll(pageable);

        return providersPage.map(providerMapper::createResponseDtoFromEntity);
    }

    @Override
    @Transactional(readOnly = true)
    public ProviderResponseDto getProviderById(Long id) {
        logger.debug("Buscando proveedor con ID: {}", id);

        Provider provider = providerRepository.findById(id)
                .orElseThrow(() -> new ProviderNotFoundException(id));

        return providerMapper.createResponseDtoFromEntity(provider);
    }

    @Override
    public ProviderResponseDto createProvider(ProviderRequestDto requestDto) {
        logger.debug("Creando nuevo proveedor: {}", requestDto.getNombre());

        // Aplicar todas las estrategias de validación (Strategy Pattern)
        applyValidations(requestDto);

        // Crear entidad desde DTO (Factory Method Pattern)
        Provider provider = providerMapper.createEntityFromDto(requestDto);

        // Guardar en base de datos (Repository Pattern)
        Provider savedProvider = providerRepository.save(provider);

        logger.info("Proveedor creado exitosamente con ID: {}", savedProvider.getId());

        // Convertir a DTO de respuesta (Factory Method Pattern)
        return providerMapper.createResponseDtoFromEntity(savedProvider);
    }

    @Override
    public ProviderResponseDto updateProvider(Long id, ProviderRequestDto requestDto) {
        logger.debug("Actualizando proveedor con ID: {}", id);

        // Verificar que el proveedor existe
        Provider existingProvider = providerRepository.findById(id)
                .orElseThrow(() -> new ProviderNotFoundException(id));

        // Aplicar validaciones (Strategy Pattern)
        applyValidations(requestDto);

        // Actualizar la entidad con los nuevos datos (Factory Method Pattern)
        providerMapper.updateEntityFromDto(existingProvider, requestDto);

        // Guardar cambios (Repository Pattern)
        Provider updatedProvider = providerRepository.save(existingProvider);

        logger.info("Proveedor con ID {} actualizado exitosamente", id);

        // Convertir a DTO de respuesta (Factory Method Pattern)
        return providerMapper.createResponseDtoFromEntity(updatedProvider);
    }

    @Override
    public void deleteProvider(Long id) {
        logger.debug("Eliminando proveedor con ID: {}", id);

        if (!providerRepository.existsById(id)) {
            throw new ProviderNotFoundException(id);
        }

        providerRepository.deleteById(id);

        logger.info("Proveedor con ID {} eliminado exitosamente", id);
    }

    /**
     * Aplica todas las estrategias de validación registradas.
     * Este método coordina la ejecución del Strategy Pattern.
     *
     * @param requestDto DTO a validar
     */
    private void applyValidations(ProviderRequestDto requestDto) {
        for (ValidationStrategy strategy : validationStrategies) {
            logger.debug("Aplicando validación: {}", strategy.getStrategyName());
            strategy.validate(requestDto);
        }
    }
}
