package com.debris_risk_map_api.services;

import lombok.RequiredArgsConstructor;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.debris_risk_map_api.DTO.Satellite.SatelliteResponseDTO;
import com.debris_risk_map_api.exceptions.ResourceNotFoundException;
import com.debris_risk_map_api.models.enums.RiskLevel;
import com.debris_risk_map_api.models.enums.SatelliteStatus;
import com.debris_risk_map_api.repositories.SatelliteRepository;

@Service @Transactional(readOnly = true)
@RequiredArgsConstructor
public class SatelliteService {
  private final SatelliteRepository satelliteRepository;

  public Page<SatelliteResponseDTO> findAll(Pageable pageable) {
    return satelliteRepository.findAll(pageable)
      .map(SatelliteResponseDTO::from)
    ;
  }

  public SatelliteResponseDTO findById(Long id) {
    return satelliteRepository.findById(id)
      .map(SatelliteResponseDTO::from)
      .orElseThrow(() -> new ResourceNotFoundException("Satellite", id))
    ;
  }

  public Page<SatelliteResponseDTO> findActive(Pageable pageable) {
    return satelliteRepository.findByStatus(SatelliteStatus.ACTIVE, pageable)
      .map(SatelliteResponseDTO::from)
    ;
  }

  public Page<SatelliteResponseDTO> findByRiskLevel(String level, Pageable pageable) {
    RiskLevel riskLevel;

    try { riskLevel = RiskLevel.valueOf(level.toUpperCase()); }
    catch (IllegalArgumentException e) {
      throw new IllegalArgumentException("Nível de risco inválido: '%s'. Valores aceitos: LOW, MEDIUM, HIGH, CRITICAL".formatted(level));
    }

    return satelliteRepository.findByRiskLevel(riskLevel, pageable)
      .map(SatelliteResponseDTO::from)
    ;
  }
}