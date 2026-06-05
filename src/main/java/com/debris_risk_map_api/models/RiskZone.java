package com.debris_risk_map_api.models;

import java.time.Instant;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import com.debris_risk_map_api.models.enums.RiskLevel;

@Entity @Table(name = "risk_zones") @Data
@NoArgsConstructor @AllArgsConstructor @Builder
public class RiskZone {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  private Double latitude;
  private Double longitude;
  private Double altitudeKm;
  private Double density;

  @Enumerated(EnumType.STRING)
  @Column(nullable = false)
  private RiskLevel riskLevel;

  private Integer objectCount;
  private String color;

  @Column(nullable = false, updatable = false)
  private Instant createdAt;

  @PrePersist
  protected void onCreate() { createdAt = Instant.now(); }
}