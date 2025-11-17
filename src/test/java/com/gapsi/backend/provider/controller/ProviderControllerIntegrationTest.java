package com.gapsi.backend.provider.controller;

import com.gapsi.backend.BackendGapsiApplication;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.gapsi.backend.provider.dto.ProviderRequestDto;
import com.gapsi.backend.provider.entity.Provider;
import com.gapsi.backend.provider.repository.ProviderRepository;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

/**
 * Tests de integración para ProviderController.
 *
 * Levanta el contexto completo de Spring Boot y prueba los endpoints end-to-end.
 * Utiliza MockMvc para simular requests HTTP sin levantar el servidor.
 */
@SpringBootTest(classes = BackendGapsiApplication.class)
@AutoConfigureMockMvc
@DisplayName("Tests de Integración - ProviderController")
class ProviderControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ProviderRepository providerRepository;

    @Autowired
    private ObjectMapper objectMapper;

    private Provider testProvider;

    @BeforeEach
    void setUp() {
        // Limpiar la base de datos antes de cada test
        providerRepository.deleteAll();

        // Crear un proveedor de prueba
        testProvider = Provider.builder()
                .nombre("Test Provider Integration")
                .razonSocial("Test Provider S.A.")
                .direccion("Test Address 123")
                .taxId("TEST123")
                .telefono("5512345678")
                .email("test@provider.com")
                .build();

        testProvider = providerRepository.save(testProvider);
    }

    @AfterEach
    void tearDown() {
        // Limpiar después de cada test
        providerRepository.deleteAll();
    }

    @Test
    @DisplayName("GET /providers - Debe devolver lista paginada de proveedores")
    void testGetAllProviders_Success() throws Exception {
        mockMvc.perform(get("/providers")
                        .param("page", "0")
                        .param("size", "10"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.content", hasSize(1)))
                .andExpect(jsonPath("$.content[0].nombre", is("Test Provider Integration")))
                .andExpect(jsonPath("$.content[0].email", is("test@provider.com")))
                .andExpect(jsonPath("$.totalElements", is(1)))
                .andExpect(jsonPath("$.totalPages", is(1)));
    }

    @Test
    @DisplayName("GET /providers/{id} - Debe devolver un proveedor por ID")
    void testGetProviderById_Success() throws Exception {
        mockMvc.perform(get("/providers/{id}", testProvider.getId()))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.id", is(testProvider.getId().intValue())))
                .andExpect(jsonPath("$.nombre", is("Test Provider Integration")))
                .andExpect(jsonPath("$.razonSocial", is("Test Provider S.A.")))
                .andExpect(jsonPath("$.email", is("test@provider.com")));
    }

    @Test
    @DisplayName("GET /providers/{id} - Debe devolver 404 cuando el proveedor no existe")
    void testGetProviderById_NotFound() throws Exception {
        mockMvc.perform(get("/providers/{id}", 999L))
                .andExpect(status().isNotFound())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.status", is(404)))
                .andExpect(jsonPath("$.error", is("Not Found")))
                .andExpect(jsonPath("$.message", containsString("No se encontró el proveedor con ID: 999")));
    }

    @Test
    @DisplayName("POST /providers - Debe crear un nuevo proveedor correctamente")
    void testCreateProvider_Success() throws Exception {
        ProviderRequestDto requestDto = ProviderRequestDto.builder()
                .nombre("Nuevo Proveedor Integration")
                .razonSocial("Nuevo S.A.")
                .direccion("Nueva Dirección")
                .taxId("NUEVO123")
                .telefono("5599999999")
                .email("nuevo@test.com")
                .build();

        mockMvc.perform(post("/providers")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(requestDto)))
                .andExpect(status().isCreated())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.id", notNullValue()))
                .andExpect(jsonPath("$.nombre", is("Nuevo Proveedor Integration")))
                .andExpect(jsonPath("$.razonSocial", is("Nuevo S.A.")))
                .andExpect(jsonPath("$.email", is("nuevo@test.com")));
    }

    @Test
    @DisplayName("POST /providers - Debe devolver 409 cuando el nombre ya existe")
    void testCreateProvider_DuplicateName() throws Exception {
        ProviderRequestDto requestDto = ProviderRequestDto.builder()
                .nombre("Test Provider Integration") // Nombre que ya existe
                .razonSocial("Duplicado S.A.")
                .direccion("Duplicado Address")
                .taxId("DUP123")
                .telefono("5511111111")
                .email("duplicado@test.com")
                .build();

        mockMvc.perform(post("/providers")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(requestDto)))
                .andExpect(status().isConflict())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.status", is(409)))
                .andExpect(jsonPath("$.error", is("Conflict")))
                .andExpect(jsonPath("$.message", containsString("Ya existe un proveedor con el nombre")));
    }

    @Test
    @DisplayName("POST /providers - Debe devolver 400 cuando faltan campos obligatorios")
    void testCreateProvider_ValidationError() throws Exception {
        ProviderRequestDto requestDto = ProviderRequestDto.builder()
                .nombre("") // Nombre vacío (no válido)
                .email("invalid-email") // Email inválido
                .build();

        mockMvc.perform(post("/providers")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(requestDto)))
                .andExpect(status().isBadRequest())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.status", is(400)))
                .andExpect(jsonPath("$.error", is("Bad Request")))
                .andExpect(jsonPath("$.errors", notNullValue()));
    }

    @Test
    @DisplayName("DELETE /providers/{id} - Debe eliminar un proveedor correctamente")
    void testDeleteProvider_Success() throws Exception {
        mockMvc.perform(delete("/providers/{id}", testProvider.getId()))
                .andExpect(status().isNoContent());

        // Verificar que ya no existe
        mockMvc.perform(get("/providers/{id}", testProvider.getId()))
                .andExpect(status().isNotFound());
    }

    @Test
    @DisplayName("DELETE /providers/{id} - Debe devolver 404 cuando el proveedor no existe")
    void testDeleteProvider_NotFound() throws Exception {
        mockMvc.perform(delete("/providers/{id}", 999L))
                .andExpect(status().isNotFound())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.status", is(404)))
                .andExpect(jsonPath("$.error", is("Not Found")))
                .andExpect(jsonPath("$.message", containsString("No se encontró el proveedor con ID: 999")));
    }
}
