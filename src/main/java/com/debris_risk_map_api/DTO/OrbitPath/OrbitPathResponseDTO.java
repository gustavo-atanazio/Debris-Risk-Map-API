package com.debris_risk_map_api.DTO.OrbitPath;

import java.time.Instant;

import com.debris_risk_map_api.models.OrbitPath;
import com.debris_risk_map_api.models.enums.ObjectType;
import com.debris_risk_map_api.models.enums.OrbitType;

public record OrbitPathResponseDTO(
  Long id,
  ObjectType objectType,
  Long objectId,
  OrbitType orbitType,
  Double semiMajorAxis,
  Double eccentricity,
  Double inclination,
  Double periodSeconds,
  Double currentAngle,
  Double animationSpeed,
  Instant createdAt
) {
  public static OrbitPathResponseDTO from(OrbitPath orbitPath) {
    return new OrbitPathResponseDTO(
      orbitPath.getId(),
      orbitPath.getObjectType(),
      orbitPath.getObjectId(),
      orbitPath.getOrbitType(),
      orbitPath.getSemiMajorAxis(),
      orbitPath.getEccentricity(),
      orbitPath.getInclination(),
      orbitPath.getPeriodSeconds(),
      orbitPath.getCurrentAngle(),
      orbitPath.getAnimationSpeed(),
      orbitPath.getCreatedAt()
    );
  }
}