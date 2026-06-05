package com.debris_risk_map_api.controllers;

import lombok.RequiredArgsConstructor;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.debris_risk_map_api.DTO.OrbitPath.OrbitPathResponseDTO;
import com.debris_risk_map_api.services.OrbitPathService;

@RestController @RequestMapping("/orbits")
@RequiredArgsConstructor
public class OrbitPathController {
  private final OrbitPathService orbitPathService;

  @GetMapping
  public ResponseEntity<Page<OrbitPathResponseDTO>> findAll(Pageable pageable) {
    return ResponseEntity.ok(orbitPathService.findAll(pageable));
  }

  @GetMapping("/{objectId}")
  public ResponseEntity<OrbitPathResponseDTO> findByObjectId(@PathVariable Long objectId) {
    return ResponseEntity.ok(orbitPathService.findByObjectId(objectId));
  }
}