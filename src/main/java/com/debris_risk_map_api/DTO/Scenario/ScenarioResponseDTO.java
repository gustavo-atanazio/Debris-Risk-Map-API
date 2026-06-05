package com.debris_risk_map_api.DTO.Scenario;

import java.time.Instant;

import com.debris_risk_map_api.models.Scenario;

public record ScenarioResponseDTO(
  Long id,
  String name,
  String description,
  Double debrisReductionPercent,
  Integer newSatellites,
  Double collisionMultiplier,
  Boolean active,
  Instant createdAt
) {
  public static ScenarioResponseDTO from(Scenario scenario) {
    return new ScenarioResponseDTO(
      scenario.getId(),
      scenario.getName(),
      scenario.getDescription(),
      scenario.getDebrisReductionPercent(),
      scenario.getNewSatellites(),
      scenario.getCollisionMultiplier(),
      scenario.getActive(),
      scenario.getCreatedAt()
    );
  }
}