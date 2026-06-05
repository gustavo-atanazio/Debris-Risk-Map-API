package com.debris_risk_map_api.controllers;

import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.debris_risk_map_api.DTO.Analytics.AnalyticsDataResponseDTO;
import com.debris_risk_map_api.services.AnalyticsService;

@RestController @RequestMapping("/analytics")
@RequiredArgsConstructor
public class AnalyticsController {
  private final AnalyticsService analyticsService;

  @GetMapping("/summary")
  public ResponseEntity<AnalyticsDataResponseDTO> getSummary() {
    return ResponseEntity.ok(analyticsService.getSummary());
  }
}