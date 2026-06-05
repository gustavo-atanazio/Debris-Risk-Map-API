package com.debris_risk_map_api.DTO.Alert;

import java.time.Instant;

import com.debris_risk_map_api.models.Alert;
import com.debris_risk_map_api.models.enums.AlertSeverity;
import com.debris_risk_map_api.models.enums.AlertType;
import com.debris_risk_map_api.models.enums.ObjectType;

public record AlertResponseDTO(
  Long id,
  String title,
  String description,
  AlertSeverity severity,
  AlertType type,
  ObjectType sourceObjectType,
  Long sourceObjectId,
  ObjectType targetObjectType,
  Long targetObjectId,
  Double estimatedDistanceKm,
  Instant estimatedImpactAt,
  Boolean dismissed,
  Instant createdAt
) {
  public static AlertResponseDTO from(Alert alert) {
    return new AlertResponseDTO(
      alert.getId(),
      alert.getTitle(),
      alert.getDescription(),
      alert.getSeverity(),
      alert.getType(),
      alert.getSourceObjectType(),
      alert.getSourceObjectId(),
      alert.getTargetObjectType(),
      alert.getTargetObjectId(),
      alert.getEstimatedDistanceKm(),
      alert.getEstimatedImpactAt(),
      alert.getDismissed(),
      alert.getCreatedAt()
    );
  }
}