package com.api.base.excepcion;

import lombok.AllArgsConstructor;

import java.time.LocalDateTime;

/**
 * Diseño general de lo devuelto cuando algo falla
 */
public record ApiError (int errorHttp, String error, LocalDateTime fechaError) {

}
