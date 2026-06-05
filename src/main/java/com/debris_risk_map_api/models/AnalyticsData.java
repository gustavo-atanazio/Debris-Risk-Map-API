package com.debris_risk_map_api.models;

import java.time.Instant;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity @Table(name = "analytics_data") @Data
@NoArgsConstructor @AllArgsConstructor @Builder
public class AnalyticsData {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  private Integer totalSatellites;
  private Integer totalDebris;
  private Integer activeAlerts;
  private Integer criticalAlerts;
  private Double averageRisk;
  private String highestRiskOrbit;

  @Column(nullable = false)
  private Instant updatedAt;

  @PrePersist
  protected void onCreate() { updatedAt = Instant.now(); }

  @PreUpdate
  protected void onUpdate() { updatedAt = Instant.now(); }
}