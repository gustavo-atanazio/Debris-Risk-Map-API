package com.debris_risk_map_api.services;

import lombok.RequiredArgsConstructor;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.debris_risk_map_api.DTO.OrbitPath.OrbitPathResponseDTO;
import com.debris_risk_map_api.exceptions.ResourceNotFoundException;
import com.debris_risk_map_api.models.enums.ObjectType;
import com.debris_risk_map_api.repositories.OrbitPathRepository;

@Service @Transactional(readOnly = true)
@RequiredArgsConstructor
public class OrbitPathService {
  private final OrbitPathRepository orbitPathRepository;

  public Page<OrbitPathResponseDTO> findAll(Pageable pageable) {
    return orbitPathRepository.findAll(pageable)
      .map(OrbitPathResponseDTO::from)
    ;
  }

  public OrbitPathResponseDTO findByObjectId(Long objectId) {
    return orbitPathRepository.findByObjectTypeAndObjectId(ObjectType.SATELLITE, objectId)
      .or(() -> orbitPathRepository.findByObjectTypeAndObjectId(ObjectType.DEBRIS, objectId))
      .map(OrbitPathResponseDTO::from)
      .orElseThrow(() -> new ResourceNotFoundException(
        "Órbita não encontrada para o objeto com id: %d".formatted(objectId)
      ))
    ;
  }
}