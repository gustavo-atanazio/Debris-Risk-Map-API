package com.debris_risk_map_api.controllers;

import jakarta.validation.Valid;

import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.debris_risk_map_api.DTO.Simulation.SimulationAdvanceRequestDTO;
import com.debris_risk_map_api.DTO.Simulation.SimulationSettingsRequestDTO;
import com.debris_risk_map_api.DTO.Simulation.SimulationStateResponseDTO;
import com.debris_risk_map_api.services.SimulationService;

@RestController @RequestMapping("/simulation")
@RequiredArgsConstructor
public class SimulationController {
  private final SimulationService simulationService;

  @GetMapping
  public ResponseEntity<SimulationStateResponseDTO> getState() {
    return ResponseEntity.ok(simulationService.getState());
  }

  @PostMapping("/advance")
  public ResponseEntity<SimulationStateResponseDTO> advance(
    @Valid @RequestBody SimulationAdvanceRequestDTO request
  ) {
    return ResponseEntity.ok(simulationService.advance(request));
  }

  @PostMapping("/reset")
  public ResponseEntity<SimulationStateResponseDTO> reset() {
    return ResponseEntity.ok(simulationService.reset());
  }

  @PostMapping("/settings")
  public ResponseEntity<SimulationStateResponseDTO> updateSettings(
    @RequestBody SimulationSettingsRequestDTO request
  ) {
    return ResponseEntity.ok(simulationService.updateSettings(request));
  }
}