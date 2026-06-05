package com.debris_risk_map_api.exceptions;

import java.time.Instant;
import java.util.stream.Collectors;

import jakarta.servlet.http.HttpServletRequest;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

@RestControllerAdvice
public class GlobalExceptionHandler {
  @ExceptionHandler(ResourceNotFoundException.class)
  public ResponseEntity<ErrorResponse> handleNotFound(
    ResourceNotFoundException ex,
    HttpServletRequest request
  ) {
    return ResponseEntity
      .status(HttpStatus.NOT_FOUND)
      .body(new ErrorResponse(
        Instant.now(),
        HttpStatus.NOT_FOUND.value(),
        ex.getMessage(),
        request.getRequestURI()
      ))
    ;
  }

  @ExceptionHandler(SimulationException.class)
  public ResponseEntity<ErrorResponse> handleSimulation(
    SimulationException ex,
    HttpServletRequest request
  ) {
    return ResponseEntity
      .status(HttpStatus.UNPROCESSABLE_CONTENT)
      .body(new ErrorResponse(
        Instant.now(),
        HttpStatus.UNPROCESSABLE_CONTENT.value(),
        ex.getMessage(),
        request.getRequestURI()
      ))
    ;
  }

  @ExceptionHandler(MethodArgumentNotValidException.class)
  public ResponseEntity<ErrorResponse> handleValidation(
    MethodArgumentNotValidException ex,
    HttpServletRequest request
  ) {
    String message = ex.getBindingResult().getFieldErrors().stream()
      .map(fe -> "'%s': %s".formatted(fe.getField(), fe.getDefaultMessage()))
      .collect(Collectors.joining("; "))
    ;

    return ResponseEntity
      .status(HttpStatus.BAD_REQUEST)
      .body(new ErrorResponse(
        Instant.now(),
        HttpStatus.BAD_REQUEST.value(),
        "Erro de validação: " + message,
        request.getRequestURI()
      ))
    ;
  }

  @ExceptionHandler(MethodArgumentTypeMismatchException.class)
  public ResponseEntity<ErrorResponse> handleTypeMismatch(
    MethodArgumentTypeMismatchException ex,
    HttpServletRequest request
  ) {
    return ResponseEntity
      .status(HttpStatus.BAD_REQUEST)
      .body(new ErrorResponse(
        Instant.now(),
        HttpStatus.BAD_REQUEST.value(),
        "Valor inválido para o parâmetro '%s': %s".formatted(ex.getName(), ex.getValue()),
        request.getRequestURI()
      ))
    ;
  }

  @ExceptionHandler(IllegalArgumentException.class)
  public ResponseEntity<ErrorResponse> handleIllegalArgument(
    IllegalArgumentException ex,
    HttpServletRequest request
  ) {
    return ResponseEntity
      .status(HttpStatus.BAD_REQUEST)
      .body(new ErrorResponse(
        Instant.now(),
        HttpStatus.BAD_REQUEST.value(),
        ex.getMessage(),
        request.getRequestURI()
      ))
    ;
  }

  @ExceptionHandler(Exception.class)
  public ResponseEntity<ErrorResponse> handleGeneric(
    Exception ex,
    HttpServletRequest request
  ) {
    return ResponseEntity
      .status(HttpStatus.INTERNAL_SERVER_ERROR)
      .body(new ErrorResponse(
        Instant.now(),
        HttpStatus.INTERNAL_SERVER_ERROR.value(),
        "Erro interno no servidor",
        request.getRequestURI()
      ))
    ;
  }
}