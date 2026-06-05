package com.debris_risk_map_api.DTO.Debris;

import java.time.Instant;

import com.debris_risk_map_api.models.Debris;
import com.debris_risk_map_api.models.enums.DebrisCategory;
import com.debris_risk_map_api.models.enums.RiskLevel;

public record DebrisResponseDTO(
  Long id,
  String name,
  DebrisCategory category,
  Double sizeMeters,
  Double altitudeKm,
  Double velocityKmh,
  Double inclinationDeg,
  Double orbitalRadius,
  Double orbitalAngle,
  Double latitude,
  Double longitude,
  RiskLevel riskLevel,
  String source,
  String color,
  Instant createdAt,
  Instant updatedAt
) {
  public static DebrisResponseDTO from(Debris debris) {
    return new DebrisResponseDTO(
      debris.getId(),
      debris.getName(),
      debris.getCategory(),
      debris.getSizeMeters(),
      debris.getAltitudeKm(),
      debris.getVelocityKmh(),
      debris.getInclinationDeg(),
      debris.getOrbitalRadius(),
      debris.getOrbitalAngle(),
      debris.getLatitude(),
      debris.getLongitude(),
      debris.getRiskLevel(),
      debris.getSource(),
      debris.getColor(),
      debris.getCreatedAt(),
      debris.getUpdatedAt()
    );
  }
}