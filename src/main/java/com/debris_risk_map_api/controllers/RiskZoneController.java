package com.debris_risk_map_api.controllers;

import java.util.List;

import lombok.RequiredArgsConstructor;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.debris_risk_map_api.DTO.RiskZone.RiskZoneResponseDTO;
import com.debris_risk_map_api.services.RiskZoneService;

@RestController @RequestMapping("/risk-zones")
@RequiredArgsConstructor
public class RiskZoneController {
  private final RiskZoneService riskZoneService;

  @GetMapping
  public ResponseEntity<Page<RiskZoneResponseDTO>> findAll(Pageable pageable) {
    return ResponseEntity.ok(riskZoneService.findAll(pageable));
  }

  @GetMapping("/global")
  public ResponseEntity<List<RiskZoneResponseDTO>> findGlobal() {
    return ResponseEntity.ok(riskZoneService.findGlobal());
  }
}