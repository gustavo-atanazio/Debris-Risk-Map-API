package com.debris_risk_map_api.services;

import java.util.ArrayList;
import java.util.List;

import lombok.RequiredArgsConstructor;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.debris_risk_map_api.DTO.Debris.DebrisResponseDTO;
import com.debris_risk_map_api.DTO.OrbitalObject.OrbitalObjectResponseDTO;
import com.debris_risk_map_api.DTO.Satellite.SatelliteResponseDTO;
import com.debris_risk_map_api.exceptions.ResourceNotFoundException;
import com.debris_risk_map_api.models.enums.ObjectType;
import com.debris_risk_map_api.repositories.DebrisRepository;
import com.debris_risk_map_api.repositories.SatelliteRepository;

@Service @Transactional(readOnly = true)
@RequiredArgsConstructor
public class OrbitalObjectService {
  private final SatelliteRepository satelliteRepository;
  private final DebrisRepository debrisRepository;

  public Page<OrbitalObjectResponseDTO> findAll(Pageable pageable) {
    List<OrbitalObjectResponseDTO> combined = new ArrayList<>();

    satelliteRepository.findAll().forEach(s ->
      combined.add(new OrbitalObjectResponseDTO(ObjectType.SATELLITE, SatelliteResponseDTO.from(s)))
    );
    debrisRepository.findAll().forEach(d ->
      combined.add(new OrbitalObjectResponseDTO(ObjectType.DEBRIS, DebrisResponseDTO.from(d)))
    );

    int start = (int) pageable.getOffset();
    int end = Math.min(start + pageable.getPageSize(), combined.size());
    List<OrbitalObjectResponseDTO> page = start >= combined.size()
      ? List.of()
      : combined.subList(start, end)
    ;

    return new PageImpl<>(page, pageable, combined.size());
  }

  public OrbitalObjectResponseDTO findById(Long id) {
    return satelliteRepository.findById(id)
      .map(s -> new OrbitalObjectResponseDTO(ObjectType.SATELLITE, SatelliteResponseDTO.from(s)))
      .or(() -> debrisRepository.findById(id)
        .map(d -> new OrbitalObjectResponseDTO(ObjectType.DEBRIS, DebrisResponseDTO.from(d)))
      )
      .orElseThrow(() -> new ResourceNotFoundException(
        "Objeto orbital não encontrado com id: %d".formatted(id)
      ))
    ;
  }
}