package com.debris_risk_map_api.repositories;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.debris_risk_map_api.models.Satellite;
import com.debris_risk_map_api.models.enums.RiskLevel;
import com.debris_risk_map_api.models.enums.SatelliteStatus;

public interface SatelliteRepository extends JpaRepository<Satellite, Long> {
  Page<Satellite> findByStatus(SatelliteStatus status, Pageable pageable);
  Page<Satellite> findByRiskLevel(RiskLevel riskLevel, Pageable pageable);
}