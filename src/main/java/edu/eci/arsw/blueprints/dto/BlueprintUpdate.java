package edu.eci.arsw.blueprints.dto;

import java.util.List;

/**
 * Payload enviado por broadcast a los suscriptores del topico
 * /topic/blueprints.{author}.{name} cuando alguien dibuja un punto.
 */
public record BlueprintUpdate(String author, String name, List<PointDto> points) {}
