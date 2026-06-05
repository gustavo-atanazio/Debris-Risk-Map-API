package com.debris_risk_map_api.DTO.Simulation;

public record SimulationSettingsRequestDTO(
  Double speedMultiplier,
  Boolean heatmapEnabled,
  Boolean orbitalLinesEnabled,
  Boolean satelliteVisibility,
  Boolean debrisVisibility
) {}