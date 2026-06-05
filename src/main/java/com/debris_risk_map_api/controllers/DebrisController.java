package com.debris_risk_map_api.controllers;

import lombok.RequiredArgsConstructor;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.debris_risk_map_api.DTO.Debris.DebrisResponseDTO;
import com.debris_risk_map_api.services.DebrisService;

@RestController @RequestMapping("/debris")
@RequiredArgsConstructor
public class DebrisController {
  private final DebrisService debrisService;

  @GetMapping
  public ResponseEntity<Page<DebrisResponseDTO>> findAll(Pageable pageable) {
    return ResponseEntity.ok(debrisService.findAll(pageable));
  }

  @GetMapping("/{id}")
  public ResponseEntity<DebrisResponseDTO> findById(@PathVariable Long id) {
    return ResponseEntity.ok(debrisService.findById(id));
  }

  @GetMapping("/category/{category}")
  public ResponseEntity<Page<DebrisResponseDTO>> findByCategory(
    @PathVariable String category,
    Pageable pageable
  ) {
    return ResponseEntity.ok(debrisService.findByCategory(category, pageable));
  }

  @GetMapping("/risk/{level}")
  public ResponseEntity<Page<DebrisResponseDTO>> findByRiskLevel(
    @PathVariable String level,
    Pageable pageable
  ) {
    return ResponseEntity.ok(debrisService.findByRiskLevel(level, pageable));
  }
}