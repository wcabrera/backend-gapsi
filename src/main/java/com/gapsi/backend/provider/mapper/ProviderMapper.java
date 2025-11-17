package com.gapsi.backend.provider.mapper;

import com.gapsi.backend.provider.dto.ProviderRequestDto;
import com.gapsi.backend.provider.dto.ProviderResponseDto;
import com.gapsi.backend.provider.entity.Provider;
import org.springframework.stereotype.Component;

/**
 * Patrón de diseño aplicado: Factory Method Pattern
 *
 * Explicación:
 * El patrón Factory Method define una interfaz para crear objetos,
 * pero permite a las subclases decidir qué clase instanciar.
 * En este caso, centralizamos la creación y conversión de objetos
 * Provider desde y hacia DTOs.
 */
@Component
public class ProviderMapper {

    /**
     * Factory Method: Crea una entidad Provider desde un DTO de request.
     *
     * @param requestDto DTO con los datos del proveedor
     * @return nueva instancia de Provider
     */
    public Provider createEntityFromDto(ProviderRequestDto requestDto) {
        if (requestDto == null) {
            return null;
        }

        return Provider.builder()
                .nombre(requestDto.getNombre())
                .razonSocial(requestDto.getRazonSocial())
                .direccion(requestDto.getDireccion())
                .taxId(requestDto.getTaxId())
                .telefono(requestDto.getTelefono())
                .email(requestDto.getEmail())
                .build();
    }

    /**
     * Factory Method: Crea un DTO de response desde una entidad Provider.
     *
     * @param provider entidad Provider
     * @return DTO de respuesta
     */
    public ProviderResponseDto createResponseDtoFromEntity(Provider provider) {
        if (provider == null) {
            return null;
        }

        return ProviderResponseDto.builder()
                .id(provider.getId())
                .nombre(provider.getNombre())
                .razonSocial(provider.getRazonSocial())
                .direccion(provider.getDireccion())
                .taxId(provider.getTaxId())
                .telefono(provider.getTelefono())
                .email(provider.getEmail())
                .build();
    }

    /**
     * Actualiza una entidad Provider existente con datos del DTO.
     * Este método es útil para operaciones de actualización.
     *
     * @param provider entidad a actualizar
     * @param requestDto DTO con los nuevos datos
     */
    public void updateEntityFromDto(Provider provider, ProviderRequestDto requestDto) {
        if (provider == null || requestDto == null) {
            return;
        }

        provider.setNombre(requestDto.getNombre());
        provider.setRazonSocial(requestDto.getRazonSocial());
        provider.setDireccion(requestDto.getDireccion());
        provider.setTaxId(requestDto.getTaxId());
        provider.setTelefono(requestDto.getTelefono());
        provider.setEmail(requestDto.getEmail());
    }
}
