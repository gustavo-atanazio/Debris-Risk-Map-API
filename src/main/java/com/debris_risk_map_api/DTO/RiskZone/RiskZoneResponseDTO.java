package com.debris_risk_map_api.DTO.RiskZone;

import java.time.Instant;

import com.debris_risk_map_api.models.RiskZone;
import com.debris_risk_map_api.models.enums.RiskLevel;

public record RiskZoneResponseDTO(
  Long id,
  Double latitude,
  Double longitude,
  Double altitudeKm,
  Double density,
  RiskLevel riskLevel,
  Integer objectCount,
  String color,
  Instant createdAt
) {
  public static RiskZoneResponseDTO from(RiskZone riskZone) {
    return new RiskZoneResponseDTO(
      riskZone.getId(),
      riskZone.getLatitude(),
      riskZone.getLongitude(),
      riskZone.getAltitudeKm(),
      riskZone.getDensity(),
      riskZone.getRiskLevel(),
      riskZone.getObjectCount(),
      riskZone.getColor(),
      riskZone.getCreatedAt()
    );
  }
}