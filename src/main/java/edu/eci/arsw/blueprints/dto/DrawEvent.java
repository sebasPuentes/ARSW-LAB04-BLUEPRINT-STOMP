package edu.eci.arsw.blueprints.dto;

/**
 * Payload recibido desde el cliente via STOMP cuando dibuja un punto.
 * El cliente publica a /app/draw con este body.
 */
public record DrawEvent(String author, String name, PointDto point) {}
