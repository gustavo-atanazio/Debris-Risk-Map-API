package com.debris_risk_map_api.DTO.Satellite;

import java.time.Instant;

import com.debris_risk_map_api.models.Satellite;
import com.debris_risk_map_api.models.enums.RiskLevel;
import com.debris_risk_map_api.models.enums.SatelliteStatus;

public record SatelliteResponseDTO(
  Long id,
  String name,
  String code,
  SatelliteStatus status,
  Double altitudeKm,
  Double velocityKmh,
  Double inclinationDeg,
  Double orbitalRadius,
  Double orbitalAngle,
  Double latitude,
  Double longitude,
  RiskLevel riskLevel,
  String operator,
  Instant launchedAt,
  String description,
  String color,
  Instant createdAt,
  Instant updatedAt
) {
  public static SatelliteResponseDTO from(Satellite satellite) {
    return new SatelliteResponseDTO(
      satellite.getId(),
      satellite.getName(),
      satellite.getCode(),
      satellite.getStatus(),
      satellite.getAltitudeKm(),
      satellite.getVelocityKmh(),
      satellite.getInclinationDeg(),
      satellite.getOrbitalRadius(),
      satellite.getOrbitalAngle(),
      satellite.getLatitude(),
      satellite.getLongitude(),
      satellite.getRiskLevel(),
      satellite.getOperator(),
      satellite.getLaunchedAt(),
      satellite.getDescription(),
      satellite.getColor(),
      satellite.getCreatedAt(),
      satellite.getUpdatedAt()
    );
  }
}