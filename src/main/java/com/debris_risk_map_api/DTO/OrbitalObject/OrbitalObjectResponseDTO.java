package com.debris_risk_map_api.DTO.OrbitalObject;

import com.debris_risk_map_api.models.enums.ObjectType;

public record OrbitalObjectResponseDTO(
  ObjectType type,
  Object data
) {}