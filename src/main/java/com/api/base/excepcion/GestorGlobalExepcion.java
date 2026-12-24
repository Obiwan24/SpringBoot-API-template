package com.api.base.excepcion;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.time.ZoneOffset;

@RestControllerAdvice
public class GestorGlobalExepcion {
    @ExceptionHandler(RecursoNoEncontradoExcepcion.class)
    public ResponseEntity<ApiError> manejarNoEncontrado(RecursoNoEncontradoExcepcion excepcion) {
        ApiError error = new ApiError(HttpStatus.NOT_FOUND.value(),
                excepcion.getMessage(),
                LocalDateTime.now(ZoneOffset.UTC));
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }
}
