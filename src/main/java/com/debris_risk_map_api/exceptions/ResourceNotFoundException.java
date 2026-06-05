package com.debris_risk_map_api.exceptions;

public class ResourceNotFoundException extends RuntimeException {
  public ResourceNotFoundException(String resourceName, Long id) {
    super("Recurso '%s' não encontrado com id: %d".formatted(resourceName, id));
  }

  public ResourceNotFoundException(String message) { super(message); }
}