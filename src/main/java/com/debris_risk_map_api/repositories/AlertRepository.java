package com.debris_risk_map_api.repositories;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.debris_risk_map_api.models.Alert;

public interface AlertRepository extends JpaRepository<Alert, Long> {
  Page<Alert> findByDismissedFalse(Pageable pageable);
}