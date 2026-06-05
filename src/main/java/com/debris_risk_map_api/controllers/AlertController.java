package com.debris_risk_map_api.controllers;

import lombok.RequiredArgsConstructor;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.debris_risk_map_api.DTO.Alert.AlertResponseDTO;
import com.debris_risk_map_api.services.AlertService;

@RestController @RequestMapping("/alerts")
@RequiredArgsConstructor
public class AlertController {
  private final AlertService alertService;

  @GetMapping
  public ResponseEntity<Page<AlertResponseDTO>> findAll(Pageable pageable) {
    return ResponseEntity.ok(alertService.findAll(pageable));
  }

  @GetMapping("/active")
  public ResponseEntity<Page<AlertResponseDTO>> findActive(Pageable pageable) {
    return ResponseEntity.ok(alertService.findActive(pageable));
  }

  @GetMapping("/{id}")
  public ResponseEntity<AlertResponseDTO> findById(@PathVariable Long id) {
    return ResponseEntity.ok(alertService.findById(id));
  }
}