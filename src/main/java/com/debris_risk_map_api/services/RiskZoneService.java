package com.debris_risk_map_api.services;

import java.util.List;

import lombok.RequiredArgsConstructor;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.debris_risk_map_api.DTO.RiskZone.RiskZoneResponseDTO;
import com.debris_risk_map_api.repositories.RiskZoneRepository;

@Service @Transactional(readOnly = true)
@RequiredArgsConstructor
public class RiskZoneService {
  private final RiskZoneRepository riskZoneRepository;

  public Page<RiskZoneResponseDTO> findAll(Pageable pageable) {
    return riskZoneRepository.findAll(pageable)
      .map(RiskZoneResponseDTO::from)
    ;
  }

  public List<RiskZoneResponseDTO> findGlobal() {
    return riskZoneRepository.findAll().stream()
      .map(RiskZoneResponseDTO::from)
      .toList()
    ;
  }
}