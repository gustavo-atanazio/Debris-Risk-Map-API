package com.debris_risk_map_api.repositories;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.debris_risk_map_api.models.Debris;
import com.debris_risk_map_api.models.enums.DebrisCategory;
import com.debris_risk_map_api.models.enums.RiskLevel;

public interface DebrisRepository extends JpaRepository<Debris, Long> {
  Page<Debris> findByCategory(DebrisCategory category, Pageable pageable);
  Page<Debris> findByRiskLevel(RiskLevel riskLevel, Pageable pageable);
}