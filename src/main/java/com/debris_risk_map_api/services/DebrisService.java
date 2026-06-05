package com.debris_risk_map_api.services;

import lombok.RequiredArgsConstructor;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.debris_risk_map_api.DTO.Debris.DebrisResponseDTO;
import com.debris_risk_map_api.exceptions.ResourceNotFoundException;
import com.debris_risk_map_api.models.enums.DebrisCategory;
import com.debris_risk_map_api.models.enums.RiskLevel;
import com.debris_risk_map_api.repositories.DebrisRepository;

@Service @Transactional(readOnly = true)
@RequiredArgsConstructor
public class DebrisService {
  private final DebrisRepository debrisRepository;

  public Page<DebrisResponseDTO> findAll(Pageable pageable) {
    return debrisRepository.findAll(pageable)
      .map(DebrisResponseDTO::from)
    ;
  }

  public DebrisResponseDTO findById(Long id) {
    return debrisRepository.findById(id)
      .map(DebrisResponseDTO::from)
      .orElseThrow(() -> new ResourceNotFoundException("Debris", id))
    ;
  }

  public Page<DebrisResponseDTO> findByCategory(String category, Pageable pageable) {
    DebrisCategory debrisCategory;

    try { debrisCategory = DebrisCategory.valueOf(category.toUpperCase()); }
    catch (IllegalArgumentException e) {
      throw new IllegalArgumentException("Categoria inválida: '%s'. Valores aceitos: MICRO, SMALL, MEDIUM, LARGE".formatted(category));
    }

    return debrisRepository.findByCategory(debrisCategory, pageable)
      .map(DebrisResponseDTO::from)
    ;
  }

  public Page<DebrisResponseDTO> findByRiskLevel(String level, Pageable pageable) {
    RiskLevel riskLevel;

    try { riskLevel = RiskLevel.valueOf(level.toUpperCase()); }
    catch (IllegalArgumentException e) {
      throw new IllegalArgumentException("Nível de risco inválido: '%s'. Valores aceitos: LOW, MEDIUM, HIGH, CRITICAL".formatted(level));
    }

    return debrisRepository.findByRiskLevel(riskLevel, pageable)
      .map(DebrisResponseDTO::from)
    ;
  }
}