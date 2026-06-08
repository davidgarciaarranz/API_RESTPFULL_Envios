# Explicación del proyecto y enfoque en la capa `service`

## Resumen del proyecto

Esta aplicación es una práctica de gestión de envíos construida con **Spring Boot** y **Spring Data JPA**. La aplicación expone una API REST para listar envíos, crear pedidos, actualizar destinos y borrar pedidos.

El proyecto está organizado en capas tradicionales:

- `controller`: expone los endpoints REST y recibe las solicitudes HTTP.
- `service`: contiene la lógica de negocio y orquesta operaciones entre repositorios y mappers.
- `repository`: acceso a la base de datos con Spring Data JPA.
- `entity`: modelos persistentes que representan tablas en la base de datos.
- `dto`: objetos de transferencia usados en la API.
- `mapper`: convierte entre `Entity` y `DTO`.

## Enfoque principal: capa `service`

La capa `service` es el corazón de la lógica de negocio del sistema. En este proyecto está formada por:

- `EnvioService`: interfaz que define los casos de uso.
- `EnvioServiceImpl`: implementación concreta que contiene la lógica de negocio.

### Responsabilidades de `EnvioServiceImpl`

`EnvioServiceImpl` actúa como coordinador entre las siguientes piezas:

- `EnvioRepository`: opera con la entidad principal `PeticionEnvio`.
- `SolicitanteRespository`: busca si ya existe un solicitante por DNI.
- `MapperSolicitudDto`: convierte entre DTOs y entidades.

### Métodos clave

1. `findAllPedidos()`
   - Llama a `repo.findAll()` para obtener todas las peticiones de envío.
   - Usa el mapper para convertir cada `PeticionEnvio` a `EnvioDto`.
   - Retorna una lista de DTOs listos para la API.

2. `getEnvios(BusquedaDeEnvioDto filtro)`
   - Recibe un filtro de búsqueda con parámetros como DNI, nombre y fechas.
   - Invoca `repo.buscar(filtro)` en el repositorio personalizado.
   - Convierte el resultado a `EnvioDto`.

3. `hacerPedido(EnvioDto pedido)`
   - Convierte el DTO entrante a entidad con `mapper.toEntity(pedido)`.
   - Genera un código único `UUID` y marca la fecha de creación con `LocalDateTime.now()`.
   - Comprueba si ya existe un solicitante con el mismo DNI usando `solicitanteRepo.findByDni(...)`.
   - Si el solicitante ya existe, lo reutiliza para evitar duplicados.
   - Guarda la entidad en la base de datos y retorna el `codigoEnvio` generado.

4. `actualizarDestino(String codigo, UbicacionDto dto)`
   - Busca el envío por `codigoEnvio`.
   - Actualiza sólo la ubicación de destino (`dirDestino`) con los datos de `UbicacionDto`.
   - Guarda la entidad modificada y devuelve el `EnvioDto` actualizado.

5. `borrarPedido(String codigo)`
   - Comprueba si existe el envío con `repo.existsByCodigoEnvio(codigo)`.
   - Si existe, lo busca y elimina con `repo.delete(envio)`.

## Lógica de mapeo y DTOs

La conversión entre entidades y DTOs se realiza en `MapperSolicitudDto`.

### `MapperSolicitudDto` tiene tres métodos principales:

- `toDto(PeticionEnvio env)`: convierte `PeticionEnvio` a `PeticionEnvioDto`.
- `toDTO(PeticionEnvio envio)`: convierte `PeticionEnvio` a `EnvioDto`.
- `toEntity(EnvioDto envio)`: convierte `EnvioDto` a `PeticionEnvio`.

### Qué mapea cada método:

- `EnvioDto` incluye:
  - `codigo`
  - `fechaCreacion`
  - `datosMercancia`
  - `solicitante` (`SolicitanteDto`)
  - `origen` (`UbicacionDto`)
  - `destino` (`UbicacionDto`)

- `MapperSolicitudDto.toDTO(...)` construye el DTO principal a partir de la entidad:
  - mapea `Solicitante` a `SolicitanteDto`
  - mapea origen y destino a dos `UbicacionDto`

- `MapperSolicitudDto.toEntity(...)` genera la entidad de dominio a partir del DTO:
  - crea `Solicitante` con DNI, nombre y teléfono
  - crea `Ubicacion` para origen y destino

### Por qué es importante esta capa de mapeo

- Separa la estructura interna de la base de datos de la forma en que la API expone los datos.
- Permite validar y normalizar la entrada/salida sin acoplar el controller a las entidades JPA.
- Facilita cambios futuros: si una entidad cambia, solo hay que ajustar el mapper, no todo el flujo.

## Flujo de petición típico

1. El cliente llama al endpoint en `EnvioController`.
2. El controller construye los DTOs o lee el DTO ya recibido en el cuerpo de la petición.
3. El controller delega a `EnvioService`.
4. `EnvioServiceImpl` aplica la lógica de negocio y usa `MapperSolicitudDto` para convertir datos.
5. El repositorio persiste o consulta las entidades.
6. El servicio devuelve el resultado como DTO al controller.
7. El controller retorna la respuesta HTTP.

## Conclusión

La capa `service` de este proyecto hace más que simplemente pasar datos entre controller y repositorio. Contiene la lógica de:

- creación de pedidos con generación de código y fecha,
- evitación de duplicados de solicitantes,
- actualización parcial de la ubicación de destino,
- consulta con filtros,
- conversión entre DTOs y entidades.

El `mapper` es la pieza que mantiene el código limpio y modular, separando la lógica de datos de la lógica de negocio.
