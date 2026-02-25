package edu.eci.arsw.blueprints.dto;

/**
 * DTO para coordenadas de un punto en los mensajes WebSocket.
 * Separado del Point JPA @Embeddable del modelo.
 */
public record PointDto(int x, int y) {}
