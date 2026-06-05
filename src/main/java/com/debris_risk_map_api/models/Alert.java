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

import com.debris_risk_map_api.models.enums.AlertSeverity;
import com.debris_risk_map_api.models.enums.AlertType;
import com.debris_risk_map_api.models.enums.ObjectType;

@Entity @Table(name = "alerts") @Data
@NoArgsConstructor @AllArgsConstructor @Builder
public class Alert {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(nullable = false)
  private String title;

  @Column(columnDefinition = "TEXT")
  private String description;

  @Enumerated(EnumType.STRING)
  @Column(nullable = false)
  private AlertSeverity severity;

  @Enumerated(EnumType.STRING)
  @Column(nullable = false)
  private AlertType type;

  @Enumerated(EnumType.STRING)
  private ObjectType sourceObjectType;

  private Long sourceObjectId;

  @Enumerated(EnumType.STRING)
  private ObjectType targetObjectType;

  private Long targetObjectId;

  private Double estimatedDistanceKm;
  private Instant estimatedImpactAt;

  @Column(nullable = false)
  @Builder.Default
  private Boolean dismissed = false;

  @Column(nullable = false, updatable = false)
  private Instant createdAt;

  @PrePersist
  protected void onCreate() {
    createdAt = Instant.now();

    if (dismissed == null) dismissed = false;
  }
}