package com.debris_risk_map_api.services;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.List;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.debris_risk_map_api.DTO.Simulation.SimulationAdvanceRequestDTO;
import com.debris_risk_map_api.DTO.Simulation.SimulationSettingsRequestDTO;
import com.debris_risk_map_api.DTO.Simulation.SimulationStateResponseDTO;
import com.debris_risk_map_api.exceptions.SimulationException;
import com.debris_risk_map_api.models.OrbitPath;
import com.debris_risk_map_api.models.SimulationState;
import com.debris_risk_map_api.repositories.OrbitPathRepository;
import com.debris_risk_map_api.repositories.SimulationStateRepository;

@Service
@RequiredArgsConstructor
public class SimulationService {
  private final SimulationStateRepository simulationStateRepository;
  private final OrbitPathRepository orbitPathRepository;

  private static final Instant INITIAL_SIMULATION_TIME = Instant.parse("2026-01-01T00:00:00Z");
  private static final Double INITIAL_SPEED_MULTIPLIER = 1.0;

  @Transactional(readOnly = true)
  public SimulationStateResponseDTO getState() {
    return simulationStateRepository.findAll().stream()
      .findFirst()
      .map(SimulationStateResponseDTO::from)
      .orElseThrow(() -> new SimulationException("Estado de simulação não encontrado"))
    ;
  }

  @Transactional
  public SimulationStateResponseDTO advance(SimulationAdvanceRequestDTO request) {
    SimulationState state = simulationStateRepository.findAll().stream()
      .findFirst()
      .orElseThrow(() -> new SimulationException("Estado de simulação não encontrado"))
    ;

    Instant current = state.getCurrentSimulationTime() != null
      ? state.getCurrentSimulationTime()
      : INITIAL_SIMULATION_TIME
    ;

    state.setCurrentSimulationTime(current.plus(request.hours(), ChronoUnit.HOURS));

    // Recalculate orbital angles based on period
    double elapsedSeconds = request.hours() * 3600.0;
    List<OrbitPath> orbits = orbitPathRepository.findAll();

    for (OrbitPath orbit : orbits) {
      if (orbit.getPeriodSeconds() != null && orbit.getPeriodSeconds() > 0) {
        double angle = orbit.getCurrentAngle() != null ? orbit.getCurrentAngle() : 0.0;
        double angularVelocity = 360.0 / orbit.getPeriodSeconds();
        double newAngle = (angle + angularVelocity * elapsedSeconds) % 360.0;

        orbit.setCurrentAngle(newAngle);
      }
    }

    orbitPathRepository.saveAll(orbits);

    return SimulationStateResponseDTO.from(simulationStateRepository.save(state));
  }

  @Transactional
  public SimulationStateResponseDTO reset() {
    SimulationState state = simulationStateRepository.findAll().stream()
      .findFirst()
      .orElseThrow(() -> new SimulationException("Estado de simulação não encontrado"))
    ;

    state.setCurrentSimulationTime(INITIAL_SIMULATION_TIME);
    state.setSpeedMultiplier(INITIAL_SPEED_MULTIPLIER);
    state.setSelectedScenario(null);
    state.setHeatmapEnabled(false);
    state.setOrbitalLinesEnabled(true);
    state.setSatelliteVisibility(true);
    state.setDebrisVisibility(true);

    return SimulationStateResponseDTO.from(simulationStateRepository.save(state));
  }

  @Transactional
  public SimulationStateResponseDTO updateSettings(SimulationSettingsRequestDTO request) {
    SimulationState state = simulationStateRepository.findAll().stream()
      .findFirst()
      .orElseThrow(() -> new SimulationException("Estado de simulação não encontrado"))
    ;

    if (request.speedMultiplier() != null) state.setSpeedMultiplier(request.speedMultiplier());
    if (request.heatmapEnabled() != null) state.setHeatmapEnabled(request.heatmapEnabled());
    if (request.orbitalLinesEnabled() != null) state.setOrbitalLinesEnabled(request.orbitalLinesEnabled());
    if (request.satelliteVisibility() != null) state.setSatelliteVisibility(request.satelliteVisibility());
    if (request.debrisVisibility() != null) state.setDebrisVisibility(request.debrisVisibility());

    return SimulationStateResponseDTO.from(simulationStateRepository.save(state));
  }
}