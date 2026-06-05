package com.debris_risk_map_api.controllers;

import lombok.RequiredArgsConstructor;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.debris_risk_map_api.DTO.OrbitalObject.OrbitalObjectResponseDTO;
import com.debris_risk_map_api.services.OrbitalObjectService;

@RestController @RequestMapping("/objects")
@RequiredArgsConstructor
public class OrbitalObjectController {
  private final OrbitalObjectService orbitalObjectService;

  @GetMapping
  public ResponseEntity<Page<OrbitalObjectResponseDTO>> findAll(Pageable pageable) {
    return ResponseEntity.ok(orbitalObjectService.findAll(pageable));
  }

  @GetMapping("/{id}")
  public ResponseEntity<OrbitalObjectResponseDTO> findById(@PathVariable Long id) {
    return ResponseEntity.ok(orbitalObjectService.findById(id));
  }
}