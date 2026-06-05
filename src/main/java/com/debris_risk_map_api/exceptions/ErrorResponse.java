package com.debris_risk_map_api.exceptions;

import java.time.Instant;

public record ErrorResponse(
  Instant timestamp,
  int status,
  String message,
  String path
) {}