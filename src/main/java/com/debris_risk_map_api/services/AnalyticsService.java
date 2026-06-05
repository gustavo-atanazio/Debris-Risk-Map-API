package com.debris_risk_map_api.services;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.debris_risk_map_api.DTO.Analytics.AnalyticsDataResponseDTO;
import com.debris_risk_map_api.exceptions.ResourceNotFoundException;
import com.debris_risk_map_api.repositories.AnalyticsDataRepository;

@Service @Transactional(readOnly = true)
@RequiredArgsConstructor
public class AnalyticsService {
  private final AnalyticsDataRepository analyticsDataRepository;

  public AnalyticsDataResponseDTO getSummary() {
    return analyticsDataRepository.findAll().stream()
      .findFirst()
      .map(AnalyticsDataResponseDTO::from)
      .orElseThrow(() -> new ResourceNotFoundException("Dados de analytics não encontrados"))
    ;
  }
}