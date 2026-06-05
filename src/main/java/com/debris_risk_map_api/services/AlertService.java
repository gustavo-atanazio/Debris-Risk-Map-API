package com.debris_risk_map_api.services;

import lombok.RequiredArgsConstructor;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.debris_risk_map_api.DTO.Alert.AlertResponseDTO;
import com.debris_risk_map_api.exceptions.ResourceNotFoundException;
import com.debris_risk_map_api.repositories.AlertRepository;

@Service @Transactional(readOnly = true)
@RequiredArgsConstructor
public class AlertService {
  private final AlertRepository alertRepository;

  public Page<AlertResponseDTO> findAll(Pageable pageable) {
    return alertRepository.findAll(pageable)
      .map(AlertResponseDTO::from)
    ;
  }

  public Page<AlertResponseDTO> findActive(Pageable pageable) {
    return alertRepository.findByDismissedFalse(pageable)
      .map(AlertResponseDTO::from)
    ;
  }

  public AlertResponseDTO findById(Long id) {
    return alertRepository.findById(id)
      .map(AlertResponseDTO::from)
      .orElseThrow(() -> new ResourceNotFoundException("Alert", id))
    ;
  }
}