package com.debris_risk_map_api.DTO.Simulation;

import java.time.Instant;

import com.debris_risk_map_api.models.SimulationState;

public record SimulationStateResponseDTO(
  Long id,
  Instant currentSimulationTime,
  Double speedMultiplier,
  Long selectedScenarioId,
  Boolean heatmapEnabled,
  Boolean orbitalLinesEnabled,
  Boolean satelliteVisibility,
  Boolean debrisVisibility,
  Instant updatedAt
) {
  public static SimulationStateResponseDTO from(SimulationState state) {
    return new SimulationStateResponseDTO(
      state.getId(),
      state.getCurrentSimulationTime(),
      state.getSpeedMultiplier(),
      state.getSelectedScenario() != null ? state.getSelectedScenario().getId() : null,
      state.getHeatmapEnabled(),
      state.getOrbitalLinesEnabled(),
      state.getSatelliteVisibility(),
      state.getDebrisVisibility(),
      state.getUpdatedAt()
    );
  }
}