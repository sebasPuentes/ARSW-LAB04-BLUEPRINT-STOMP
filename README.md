# ARSW LAB 04 - Backend STOMP (Spring Boot WebSocket)

Backend Spring Boot que integra la **API** de blueprints con **STOMP** para dibujo colaborativo en tiempo real.

## Descripcion

Este proyecto es una extension de la API REST de blueprints que agrega STOMP. Un solo servidor en el puerto `8080` sirve:

## Requisitos Previos

- **Java 21**
- **Maven 3.8+**
- **Docker** (para PostgreSQL)

## Instalacion y Ejecucion

1. **Iniciar PostgreSQL con Docker**

   ```bash
   docker-compose up -d postgres
   ```

2. **Compilar y ejecutar**

   ```bash
   mvn spring-boot:run
   ```

   O con Docker Compose completo:

   ```bash
   docker-compose up -d
   ```

   El servidor estara disponible en `http://localhost:8080`.

3. **Verificar**

   - REST: `curl http://localhost:8080/api/v1/blueprints`
   - WebSocket: conectar cliente STOMP a `ws://localhost:8080/ws-blueprints`
   - Swagger: `http://localhost:8080/swagger-ui.html`

## Protocolo STOMP

| Direccion | Destino | Payload |
|-----------|---------|---------|
| Cliente -> Servidor | `/app/draw` | `{ author, name, point: { x, y } }` |
| Servidor -> Clientes | `/topic/blueprints.{author}.{name}` | `{ author, name, points: [{ x, y }] }` |


## Tecnologias

- **Spring Boot 3.3.9** / **Java 21**
- **Spring WebSocket** (STOMP)
- **Spring Data JPA** + **PostgreSQL**
- **SpringDoc OpenAPI** (Swagger)
- **Docker**

---

## Evidencia

![alt text](docs/stompEvidencia.png)

---

**Autor:** Juan Sebastian Puentes Julio

**ARSW - Arquitecturas de Software - Escuela Colombiana de Ingenieria Julio Garavito**
