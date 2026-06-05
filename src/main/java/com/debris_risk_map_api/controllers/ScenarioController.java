package com.debris_risk_map_api.controllers;

import java.util.List;

import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.debris_risk_map_api.DTO.Scenario.ScenarioResponseDTO;
import com.debris_risk_map_api.services.ScenarioService;

@RestController @RequestMapping("/scenarios")
@RequiredArgsConstructor
public class ScenarioController {
  private final ScenarioService scenarioService;

  @GetMapping
  public ResponseEntity<List<ScenarioResponseDTO>> findAll() {
    return ResponseEntity.ok(scenarioService.findAll());
  }

  @PostMapping("/apply/{id}")
  public ResponseEntity<ScenarioResponseDTO> apply(@PathVariable Long id) {
    return ResponseEntity.ok(scenarioService.apply(id));
  }

  @PostMapping("/reset")
  public ResponseEntity<Void> reset() {
    scenarioService.reset();

    return ResponseEntity.noContent().build();
  }
}