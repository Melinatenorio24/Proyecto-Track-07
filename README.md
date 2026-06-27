# ReservasHotel

## Descripción
ReservasHotel es un proyecto de microservicios que gestiona habitaciones y reservas con integración Kafka y API Gateway.

El sistema incluye los siguientes módulos:
- `reservation-service`: expone endpoints para crear y consultar reservas.
- `room-service`: expone endpoints para crear y consultar habitaciones.
- `api-gateway`: enruta peticiones hacia los dos servicios y expone documentación Swagger.
- `common`: módulo compartido para eventos Kafka y modelos reutilizados.

## Cumplimiento de requisitos
### Funcionalidad de ambos microservicios
- `Reservation Service` y `Room Service` exponen endpoints REST correctos.
- Validan entradas y devuelven códigos HTTP adecuados: `201`, `200`, `400`, `404`.

### Integración con Kafka (producer + consumer)
- `Reservation Service` publica eventos en el topic `hotel-events`.
- `Room Service` consume esos eventos y actualiza la disponibilidad de la habitación.
- Se usa un modelo compartido `HotelEvent` en el módulo `common`.

### API Gateway configurado
- `api-gateway` responde en el puerto `8080`.
- Rutea `/api/rooms/**` hacia `Room Service` y `/api/reservations/**` hacia `Reservation Service`.

### Documentación OpenAPI
- Cada servicio (gateway, reservation, room) está configurado con `springdoc`.
- El gateway expone Swagger UI en `http://localhost:8080/swagger-ui.html`.

### Docker Compose funcional
- `docker-compose.yml` levanta `zookeeper`, `kafka`, `reservation-service`, `room-service` y `api-gateway`.
- El sistema está preparado para ejecutarse de extremo a extremo mediante Docker Compose.

## Plataforma de IA elegida y justificación
La IA elegida fue **Gemini**.

### Justificación
Gemini se usó como asistente de desarrollo para:
- analizar la arquitectura del proyecto Maven y proponer un módulo compartido `common`,
- corregir la configuración de Spring Kafka y evitar problemas de `ClassNotFoundException`,
- diseñar un `docker-compose.yml` completo y un Dockerfile compartido para los microservicios.

### Ejemplos de uso durante el desarrollo
1. Ajustar la configuración de `spring.kafka` para que `Room Service` consuma eventos JSON del `Reservation Service`.
2. Crear un módulo compartido `common` para un `HotelEvent` único y evitar incompatibilidades de clase entre servicios.
3. Redactar `docker-compose.yml` funcional con Kafka, Zookeeper, Room Service, Reservation Service y API Gateway.

## Requisitos previos
- Docker y Docker Compose instalados.
- Java 21 si se desea ejecutar localmente sin Docker.
- Maven disponible si se compila localmente.

## Ejecutar con Docker Compose
Desde la raíz del proyecto:
```bash
docker compose up --build
```

### Puertos expuestos
- `8080` - API Gateway
- `8081` - Room Service
- `8082` - Reservation Service
- `9094` - Kafka broker
- `2181` - Zookeeper

## Endpoints principales
### Gateway
- `GET http://localhost:8080/api/rooms`
- `GET http://localhost:8080/api/rooms/{id}`
- `POST http://localhost:8080/api/rooms`
- `GET http://localhost:8080/api/reservations/{id}`
- `POST http://localhost:8080/api/reservations`

### Swagger UI
- `http://localhost:8080/swagger-ui.html`

## Kafka
- Topic: `hotel-events`
- Productor: `reservation-service`
- Consumidor: `room-service`

## Notas de implementación
- `reservation-service` publica eventos Kafka con `KafkaTemplate<String, Object>`.
- `room-service` consume eventos con `@KafkaListener` y actualiza `available` según el estado de la reserva.
- El módulo `common` asegura que el tipo `com.ids.kafka.HotelEvent` sea compartido.

## Verificación rápida
1. Arrancar Docker Compose.
2. Crear una habitación en `Room Service`.
3. Crear una reserva en `Reservation Service` con estado `CONFIRMADA`.
4. Verificar que la disponibilidad de la habitación cambia según el evento Kafka.

## Observaciones
- La documentación OpenAPI está habilitada en todos los servicios mediante `springdoc`.
- `api-gateway` enruta correctamente hacia los servicios y ofrece un punto de acceso único.
