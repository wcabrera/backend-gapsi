# Backend GAPSI - Sistema de Mantenimiento de Proveedores

## Descripcion del Proyecto

Sistema backend REST desarrollado en **Java 17** con **Spring Boot 3.5.7** para la gestion de proveedores y servicios de informacion general. El proyecto implementa **Clean Architecture**, **Clean Code** y **6 Patrones de Diseno** documentados, siguiendo las mejores practicas de desarrollo de software empresarial.

**Funcionalidades principales:**
- CRUD completo de proveedores con validaciones
- Servicio de mensaje de bienvenida para pantalla principal
- Servicio de consulta de version de la aplicacion
- API REST con manejo profesional de errores
- Base de datos H2 en memoria con datos de prueba

---

## Tecnologías Utilizadas

- **Java**: 17 (LTS)
- **Spring Boot**: 3.5.7
- **Spring Data JPA**: Persistencia y acceso a datos
- **Spring Validation**: Validación de DTOs
- **H2 Database**: Base de datos en memoria
- **Lombok**: Reducción de código boilerplate
- **Maven**: Gestión de dependencias
- **SLF4J + Logback**: Logging

---

## Arquitectura del Proyecto

```
com.gapsi.backend
  - config
      - GlobalExceptionHandler.java          (Manejo global de excepciones)
  - provider
      - controller
          - ProviderController.java          (API REST)
      - service
          - ProviderService.java             (Interfaz del servicio)
          - ProviderServiceImpl.java         (Implementacion del servicio)
      - repository
          - ProviderRepository.java          (Acceso a datos)
      - entity
          - Provider.java                    (Entidad JPA)
      - dto
          - ProviderRequestDto.java          (DTO de entrada)
          - ProviderResponseDto.java         (DTO de salida)
          - ErrorResponseDto.java            (DTO de errores)
      - mapper
          - ProviderMapper.java              (Transformacion Entity a DTO)
      - validation
          - ValidationStrategy.java          (Interfaz Strategy)
          - EmailValidationStrategy.java     (Validacion de email)
          - UniqueNameValidationStrategy.java (Validacion de duplicados)
          - PhoneValidationStrategy.java     (Validacion de telefono)
      - exception
          - ProviderNotFoundException.java
          - DuplicateProviderNameException.java
  - welcome
      - controller
          - WelcomeController.java           (API REST - Mensaje de bienvenida)
      - service
          - WelcomeService.java              (Interfaz del servicio)
          - WelcomeServiceImpl.java          (Implementacion del servicio)
      - dto
          - WelcomeResponseDto.java          (DTO de respuesta)
  - version
      - controller
          - VersionController.java           (API REST - Version de la app)
      - service
          - VersionService.java              (Interfaz del servicio)
          - VersionServiceImpl.java          (Implementacion del servicio)
      - dto
          - VersionResponseDto.java          (DTO de respuesta)
  - util
      - StringUtils.java                     (Utilidades Singleton)
      - ValidationUtils.java                 (Utilidades Singleton)
```

---

## Patrones de Diseño Implementados

### 1. Service Layer / Facade Pattern

**Ubicacion**: ProviderService + ProviderServiceImpl

**Proposito**:
- Actúa como **fachada** que encapsula la lógica de negocio compleja
- Coordina operaciones entre múltiples componentes (Repository, Mapper, Validations)
- Proporciona una interfaz simplificada al controlador

**Ventajas**:
- **Separacion de responsabilidades**: aísla la lógica de negocio del controlador
- **Reutilización**: la lógica puede ser usada por múltiples clientes
- **Transaccionalidad**: manejo centralizado con @Transactional
- **Testabilidad**: fácil de mockear en pruebas unitarias

**Por que se usa aqui**:
El servicio coordina la creación de proveedores aplicando validaciones (Strategy), transformando DTOs (Factory Method) y persistiendo datos (Repository), ocultando toda esta complejidad al controlador.

---

### 2. Repository Pattern

**Ubicacion**: ProviderRepository

**Proposito**:
- Abstrae el acceso a la capa de persistencia
- Proporciona operaciones CRUD sin exponer detalles de implementación

**Ventajas**:
- **Abstraccion**: el resto del código no conoce detalles de JPA/SQL
- **Testabilidad**: se puede mockear fácilmente
- **Query Methods**: Spring genera queries automáticamente por convención de nombres
- **Mantenibilidad**: cambios en la BD no afectan a la lógica de negocio

**Por que se usa aqui**:
Spring Data JPA implementa automaticamente este patron. Definimos metodos como existsByNombre() y Spring genera el SQL necesario en tiempo de ejecucion.

**Ejemplo de uso**:
```java
// Spring genera automaticamente la implementacion
boolean exists = providerRepository.existsByNombre("Proveedor ABC");
```

---

### 3. Factory Method Pattern

**Ubicacion**: ProviderMapper

**Proposito**:
- Centraliza la creación y conversión de objetos
- Define métodos "factory" para crear instancias específicas

**Ventajas**:
- **Centralizacion**: un solo lugar para la lógica de transformación (DRY)
- **Flexibilidad**: fácil agregar transformaciones complejas
- **Mantenibilidad**: cambios en la estructura solo afectan al mapper
- **Testabilidad**: conversiones aisladas y fáciles de probar

**Por que se usa aqui**:
Los metodos createEntityFromDto() y createResponseDtoFromEntity() actuan como Factory Methods que encapsulan la creacion de objetos Provider y DTOs.

**Ejemplo de uso**:
```java
Provider provider = providerMapper.createEntityFromDto(requestDto);
ProviderResponseDto response = providerMapper.createResponseDtoFromEntity(savedProvider);
```

---

### 4. Builder Pattern

**Ubicacion**: Provider, ProviderRequestDto, ProviderResponseDto, ErrorResponseDto

**Proposito**:
- Construccion fluida y legible de objetos complejos
- Evita constructores con multiples parametros (anti-patron telescopico)

**Ventajas**:
- **Legibilidad**: código autodocumentado y fácil de entender
- **Flexibilidad**: crear objetos con diferentes combinaciones de atributos
- **Inmutabilidad**: se puede combinar con objetos inmutables
- **Mantenibilidad**: agregar campos no rompe código existente

**Por que se usa aqui**:
Lombok @Builder genera automaticamente el patron Builder. Facilita la creacion de entidades y DTOs con muchos campos.

**Ejemplo de uso**:
```java
Provider provider = Provider.builder()
    .nombre("ABC Proveedores")
    .razonSocial("ABC S.A. de C.V.")
    .email("contacto@abc.com")
    .build();
```

---

### 5. Singleton Pattern

**Ubicacion**: StringUtils, ValidationUtils

**Proposito**:
- Garantiza una unica instancia de clases utilitarias
- Proporciona un punto de acceso global controlado

**Ventajas**:
- **Eficiencia de memoria**: una sola instancia compartida
- **Control de acceso**: garantiza instancia única
- **Thread-safe**: implementación Eager Initialization
- **Testabilidad**: permite mockear si fuera necesario (vs. métodos estáticos)

**Por que se usa aqui**:
Clases utilitarias sin estado que proporcionan funciones de validacion y manipulacion de strings. El patron garantiza que no se creen multiples instancias innecesarias.

**Ejemplo de uso**:
```java
StringUtils utils = StringUtils.getInstance();
String normalized = utils.normalize("  PROVEEDOR ABC  "); // "PROVEEDOR ABC"

ValidationUtils validator = ValidationUtils.getInstance();
boolean valid = validator.isValidEmail("contacto@abc.com"); // true
```

---

### 6. Strategy Pattern

**Ubicacion**: ValidationStrategy + EmailValidationStrategy, UniqueNameValidationStrategy, PhoneValidationStrategy

**Proposito**:
- Define una familia de algoritmos (validaciones) intercambiables
- Permite agregar nuevas estrategias sin modificar código existente

**Ventajas**:
- **Open/Closed Principle**: abierto a extensión, cerrado a modificación
- **Single Responsibility**: cada estrategia tiene una sola responsabilidad
- **Flexibilidad**: combinar múltiples validaciones dinámicamente
- **Mantenibilidad**: agregar validaciones sin tocar el servicio

**Por que se usa aqui**:
El ProviderServiceImpl recibe una lista de estrategias de validacion y las aplica automaticamente. Agregar una nueva validacion solo requiere crear una nueva clase que implemente ValidationStrategy.

**Ejemplo de uso**:
```java
// En ProviderServiceImpl
private void applyValidations(ProviderRequestDto requestDto) {
    for (ValidationStrategy strategy : validationStrategies) {
        strategy.validate(requestDto); // Polimorfismo
    }
}
```

**Agregar nueva estrategia (Open/Closed)**:
```java
@Component
public class TaxIdValidationStrategy implements ValidationStrategy {
    @Override
    public void validate(ProviderRequestDto provider) {
        // Logica de validacion de Tax ID
    }

    @Override
    public String getStrategyName() {
        return "TaxIdValidation";
    }
}
// Sin modificar codigo existente
```

---

## Esquema de Base de Datos

### Tabla: `providers`

| Campo         | Tipo          | Restricciones              |
|---------------|---------------|----------------------------|
| id            | BIGINT        | PRIMARY KEY, AUTO_INCREMENT|
| nombre        | VARCHAR(100)  | NOT NULL, UNIQUE          |
| razon_social  | VARCHAR(200)  |                           |
| direccion     | VARCHAR(300)  |                           |
| tax_id        | VARCHAR(50)   |                           |
| telefono      | VARCHAR(20)   |                           |
| email         | VARCHAR(100)  |                           |

**Indices**:
- Primary Key en id
- Unique Index en nombre (evita duplicados)

---

## API REST - Endpoints

### Base URL
```
http://localhost:8080/providers
```

### 1. GET - Obtener proveedores (paginado)

```http
GET /providers?page=0&size=10
```

**Parametros de query**:
- page (opcional): Numero de pagina (default: 0)
- size (opcional): Tamano de pagina (default: 10)

**Respuesta exitosa (200 OK)**:
```json
{
  "content": [
    {
      "id": 1,
      "nombre": "Proveedor ABC",
      "razonSocial": "ABC Distribuidores S.A. de C.V.",
      "direccion": "Av. Reforma 123, CDMX",
      "taxId": "ABC123456789",
      "telefono": "5512345678",
      "email": "contacto@abc.com"
    }
  ],
  "pageable": {
    "pageNumber": 0,
    "pageSize": 10
  },
  "totalElements": 5,
  "totalPages": 1
}
```

---

### 2. GET - Obtener proveedor por ID

```http
GET /providers/1
```

**Respuesta exitosa (200 OK)**:
```json
{
  "id": 1,
  "nombre": "Proveedor ABC",
  "razonSocial": "ABC Distribuidores S.A. de C.V.",
  "direccion": "Av. Reforma 123, CDMX",
  "taxId": "ABC123456789",
  "telefono": "5512345678",
  "email": "contacto@abc.com"
}
```

**Error (404 NOT FOUND)**:
```json
{
  "timestamp": "2025-11-17T10:30:00",
  "status": 404,
  "error": "Not Found",
  "message": "No se encontro el proveedor con ID: 99",
  "path": "/providers/99"
}
```

---

### 3. POST - Crear proveedor

```http
POST /providers
Content-Type: application/json
```

**Request Body**:
```json
{
  "nombre": "Nuevo Proveedor",
  "razonSocial": "Nuevo Proveedor S.A.",
  "direccion": "Calle Principal 123",
  "taxId": "NUE123456789",
  "telefono": "5598765432",
  "email": "contacto@nuevo.com"
}
```

**Respuesta exitosa (201 CREATED)**:
```json
{
  "id": 6,
  "nombre": "Nuevo Proveedor",
  "razonSocial": "Nuevo Proveedor S.A.",
  "direccion": "Calle Principal 123",
  "taxId": "NUE123456789",
  "telefono": "5598765432",
  "email": "contacto@nuevo.com"
}
```

**Error - Nombre duplicado (409 CONFLICT)**:
```json
{
  "timestamp": "2025-11-17T10:30:00",
  "status": 409,
  "error": "Conflict",
  "message": "Ya existe un proveedor con el nombre: Nuevo Proveedor",
  "path": "/providers"
}
```

**Error - Validacion (400 BAD REQUEST)**:
```json
{
  "timestamp": "2025-11-17T10:30:00",
  "status": 400,
  "error": "Bad Request",
  "message": "Error de validacion en los campos",
  "errors": {
    "nombre": "El nombre es obligatorio",
    "email": "El email debe ser válido"
  },
  "path": "/providers"
}
```

---

### 4. PUT - Actualizar proveedor

```http
PUT /providers/1
Content-Type: application/json
```

**Request Body**:
```json
{
  "nombre": "Proveedor ABC Actualizado",
  "razonSocial": "ABC Distribuidores Actualizados S.A.",
  "direccion": "Av. Reforma 456, CDMX",
  "taxId": "ABC123456789",
  "telefono": "5512349999",
  "email": "nuevo@abc.com"
}
```

**Respuesta exitosa (200 OK)**:
```json
{
  "id": 1,
  "nombre": "Proveedor ABC Actualizado",
  "razonSocial": "ABC Distribuidores Actualizados S.A.",
  "direccion": "Av. Reforma 456, CDMX",
  "taxId": "ABC123456789",
  "telefono": "5512349999",
  "email": "nuevo@abc.com"
}
```

**Error - Proveedor no encontrado (404 NOT FOUND)**:
```json
{
  "timestamp": "2025-11-17T10:30:00",
  "status": 404,
  "error": "Not Found",
  "message": "No se encontro el proveedor con ID: 99",
  "path": "/providers/99"
}
```

**Error - Nombre duplicado (409 CONFLICT)**:
```json
{
  "timestamp": "2025-11-17T10:30:00",
  "status": 409,
  "error": "Conflict",
  "message": "Ya existe un proveedor con el nombre: Nombre Existente",
  "path": "/providers/1"
}
```

**Error - Validacion (400 BAD REQUEST)**:
```json
{
  "timestamp": "2025-11-17T10:30:00",
  "status": 400,
  "error": "Bad Request",
  "message": "Error de validacion en los campos",
  "errors": {
    "nombre": "El nombre es obligatorio",
    "email": "El email debe ser valido"
  },
  "path": "/providers/1"
}
```

---

### 5. DELETE - Eliminar proveedor

```http
DELETE /providers/1
```

**Respuesta exitosa (204 NO CONTENT)**:
```
(Sin contenido en el body)
```

**Error (404 NOT FOUND)**:
```json
{
  "timestamp": "2025-11-17T10:30:00",
  "status": 404,
  "error": "Not Found",
  "message": "No se encontro el proveedor con ID: 99",
  "path": "/providers/99"
}
```

---

## Endpoints de Informacion General

### 6. GET - Mensaje de bienvenida

```http
GET /api/welcome
```

**Proposito**: Endpoint para la pantalla principal que muestra un mensaje de bienvenida al candidato.

**Respuesta exitosa (200 OK)**:
```json
{
  "mensaje": "Bienvenido Candidato 01"
}
```

**Ejemplo de uso**:
```bash
curl -X GET "http://localhost:8080/api/welcome"
```

**Principios de Clean Code aplicados**:
- Single Responsibility Principle (SRP)
- Uso de constantes (sin magic strings)
- Service Layer Pattern
- Builder Pattern en DTOs

---

### 7. GET - Version de la aplicacion

```http
GET /api/version
```

**Proposito**: Endpoint para consultar la version actual de la aplicacion y su nombre. Util para pantallas de informacion y monitoreo.

**Respuesta exitosa (200 OK)**:
```json
{
  "version": "0.0.1-SNAPSHOT",
  "nombre": "backend-gapsi"
}
```

**Ejemplo de uso**:
```bash
curl -X GET "http://localhost:8080/api/version"
```

**Principios de Clean Code aplicados**:
- Configuracion externalizada (valores desde application.yml)
- Dependency Injection con @Value
- Service Layer Pattern
- Builder Pattern en DTOs
- No hardcoding de valores

---

## Testing con cURL

```bash
# 1. Listar proveedores
curl -X GET "http://localhost:8080/providers?page=0&size=5"

# 2. Obtener por ID
curl -X GET "http://localhost:8080/providers/1"

# 3. Crear proveedor
curl -X POST "http://localhost:8080/providers" \
  -H "Content-Type: application/json" \
  -d '{
    "nombre": "Test Provider",
    "razonSocial": "Test Provider S.A.",
    "direccion": "Test Street 123",
    "taxId": "TEST123",
    "telefono": "5512341234",
    "email": "test@provider.com"
  }'

# 4. Actualizar proveedor
curl -X PUT "http://localhost:8080/providers/1" \
  -H "Content-Type: application/json" \
  -d '{
    "nombre": "Proveedor ABC Actualizado",
    "razonSocial": "ABC Distribuidores Actualizados S.A.",
    "direccion": "Av. Reforma 456, CDMX",
    "taxId": "ABC123456789",
    "telefono": "5512349999",
    "email": "nuevo@abc.com"
  }'

# 5. Eliminar proveedor
curl -X DELETE "http://localhost:8080/providers/6"

# 6. Mensaje de bienvenida (pantalla principal)
curl -X GET "http://localhost:8080/api/welcome"

# 7. Version de la aplicacion
curl -X GET "http://localhost:8080/api/version"
```

---

## Instrucciones de Ejecución

### Requisitos Previos
- **JDK 17** instalado
- **Maven 3.6+** instalado
- **Git** (opcional)

### Pasos para ejecutar

1. **Clonar o descargar el proyecto**
```bash
cd D:\William\personal\Entrevista\GAPSI\backend-gapsi
```

2. **Compilar el proyecto**
```bash
mvn clean install
```

3. **Ejecutar la aplicación**
```bash
mvn spring-boot:run
```

O alternativamente:
```bash
java -jar target/backend-gapsi-0.0.1-SNAPSHOT.jar
```

4. **Verificar que esté funcionando**
- API REST: `http://localhost:8080/providers`
- Consola H2: `http://localhost:8080/h2-console`
  - JDBC URL: `jdbc:h2:mem:gapsidb`
  - Username: `sa`
  - Password: (vacio)

---

## Ejecutar Tests

### Tests Unitarios
```bash
# Ejecutar todos los tests
mvn test

# O ejecutar tests especificos
mvn test -Dtest="ProviderServiceImplTest,ProviderMapperTest,ValidationStrategiesTest,WelcomeServiceImplTest,VersionServiceImplTest"
```

**Resultado esperado:**
- ProviderServiceImplTest: 7 tests
- ProviderMapperTest: 6 tests
- ValidationStrategiesTest: 12 tests
- WelcomeServiceImplTest: 3 tests
- VersionServiceImplTest: 4 tests
- **Total: 32 tests unitarios - 100% exitosos**

---

## Clean Code - Principios Aplicados

### Nombres Significativos
```java
// MAL
public class PrS { }
public void sv(Pr p) { }

// BIEN
public class ProviderService { }
public void saveProvider(Provider provider) { }
```

### Métodos Pequeños (SRP - Single Responsibility Principle)
Cada método tiene una sola responsabilidad:
```java
// ProviderServiceImpl
public ProviderResponseDto createProvider(ProviderRequestDto requestDto) {
    applyValidations(requestDto);           // 1. Validar
    Provider provider = mapper.createEntityFromDto(requestDto); // 2. Mapear
    Provider saved = repository.save(provider); // 3. Guardar
    return mapper.createResponseDtoFromEntity(saved); // 4. Responder
}
```

### No Exponer Entidades al Controlador
```java
// MAL: Expone entidad directamente
@PostMapping
public Provider create(@RequestBody Provider provider) { }

// BIEN: Usa DTOs
@PostMapping
public ProviderResponseDto create(@RequestBody ProviderRequestDto dto) { }
```

### Excepciones Personalizadas
```java
// Expresivo y claro
throw new ProviderNotFoundException(id);
throw new DuplicateProviderNameException(nombre);
```

### Manejo Global de Errores
Todo centralizado en @RestControllerAdvice:
```java
@ExceptionHandler(ProviderNotFoundException.class)
public ResponseEntity<ErrorResponseDto> handleNotFound(...) {
    // Respuesta consistente para todos los endpoints
}
```

### Código Sin Duplicación (DRY)
- Mapper centraliza conversiones
- GlobalExceptionHandler centraliza manejo de errores
- Singleton utils centralizan validaciones comunes

---

## Decisiones de Diseño

### Por que DTOs en lugar de exponer entidades?
- **Seguridad**: No expones atributos internos sensibles
- **Flexibilidad**: Puedes cambiar la entidad sin romper la API
- **Validacion**: Validaciones especificas por operacion (Request vs Response)
- **Documentacion**: Contratos de API claros

### Por que Service Layer?
- **Testabilidad**: Puedes probar la lógica sin levantar el servidor
- **Reutilización**: Múltiples controladores pueden usar el mismo servicio
- **Transaccionalidad**: Control centralizado de transacciones
- **Logica de negocio**: Aislada del framework web

### Por que Strategy Pattern para validaciones?
- **Open/Closed**: Agregar validaciones sin modificar código
- **Flexibilidad**: Activar/desactivar validaciones dinámicamente
- **Testing**: Cada estrategia se prueba independientemente
- **Mantenibilidad**: Cada validación en su propia clase

---

## Recursos de Aprendizaje

- [Spring Boot Documentation](https://spring.io/projects/spring-boot)
- [Clean Code - Robert C. Martin](https://www.amazon.com/Clean-Code-Handbook-Software-Craftsmanship/dp/0132350882)
- [Design Patterns - Gang of Four](https://refactoring.guru/design-patterns)
- [SOLID Principles](https://www.digitalocean.com/community/conceptual_articles/s-o-l-i-d-the-first-five-principles-of-object-oriented-design)

---

## Autor

**William** - Proyecto de Entrevista GAPSI

**Fecha**: Noviembre 2025

**Tecnologias**: Java 17, Spring Boot 3.5.7, H2, Maven

---

## Licencia

Este proyecto es de código abierto para fines educativos y de evaluación técnica.

---

## Conclusion

Este proyecto demuestra:
- Dominio de **Java 17** y **Spring Boot 3**
- Implementacion de **6 Patrones de Diseno** documentados
- Aplicacion de **Clean Code** y **SOLID Principles**
- **Clean Architecture** con separacion de responsabilidades
- **API REST** profesional con validaciones y manejo de errores
- **Servicios adicionales** para pantalla principal (Welcome y Version)
- **Documentacion completa** y codigo autoexplicativo
- **32 tests unitarios** con 100% de exito
- **Configuracion externalizada** y buenas practicas de desarrollo

**Gracias por revisar este proyecto**
