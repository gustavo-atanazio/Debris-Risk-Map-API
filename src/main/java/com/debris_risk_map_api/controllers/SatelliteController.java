package com.debris_risk_map_api.controllers;

import lombok.RequiredArgsConstructor;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.debris_risk_map_api.DTO.Satellite.SatelliteResponseDTO;
import com.debris_risk_map_api.services.SatelliteService;

@RestController @RequestMapping("/satellites")
@RequiredArgsConstructor
public class SatelliteController {
  private final SatelliteService satelliteService;

  @GetMapping
  public ResponseEntity<Page<SatelliteResponseDTO>> findAll(Pageable pageable) {
    return ResponseEntity.ok(satelliteService.findAll(pageable));
  }

  @GetMapping("/{id}")
  public ResponseEntity<SatelliteResponseDTO> findById(@PathVariable Long id) {
    return ResponseEntity.ok(satelliteService.findById(id));
  }

  @GetMapping("/active")
  public ResponseEntity<Page<SatelliteResponseDTO>> findActive(Pageable pageable) {
    return ResponseEntity.ok(satelliteService.findActive(pageable));
  }

  @GetMapping("/risk/{level}")
  public ResponseEntity<Page<SatelliteResponseDTO>> findByRiskLevel(
    @PathVariable String level,
    Pageable pageable
  ) {
    return ResponseEntity.ok(satelliteService.findByRiskLevel(level, pageable));
  }
}