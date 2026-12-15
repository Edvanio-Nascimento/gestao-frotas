package com.edy.gestao_frotas.exception;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExcpetionHandler {


    @ExceptionHandler(VeiculoNaoEncontradoException.class)
    public ResponseEntity<ApiErrorResponse> handleVeiculoNaoEncontradoException(VeiculoNaoEncontradoException ex) {

        ApiErrorResponse error = new ApiErrorResponse(
                HttpStatus.NOT_FOUND.value(),
                ex.getMessage(),
                LocalDateTime.now()
        );

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);

    }

    @ExceptionHandler(PlacaDuplicadaException.class)
    public ResponseEntity<ApiErrorResponse> handlePlacaDuplicadaException(PlacaDuplicadaException ex) {

        ApiErrorResponse error = new ApiErrorResponse(
                HttpStatus.CONFLICT.value(),
                ex.getMessage(),
                LocalDateTime.now()
        );

        return ResponseEntity.status(HttpStatus.CONFLICT).body(error);

    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<ApiErrorResponse> handleDataIntegrityViolationException(DataIntegrityViolationException ex) {

        String origemErro = ex.getMostSpecificCause().getMessage();

        if (origemErro != null && origemErro.toLowerCase().contains("uk_veiculo_placa")) {
            ApiErrorResponse error = new ApiErrorResponse(
                    HttpStatus.CONFLICT.value(),
                    "Já existe um veículo cadastrado com esta placa.",
                    LocalDateTime.now()
            );

            return ResponseEntity.status(HttpStatus.CONFLICT).body(error);
        }

        ApiErrorResponse error = new ApiErrorResponse(
                HttpStatus.BAD_REQUEST.value(),
                "Erro de integridade nos dados enviados. Verifique as informações e tente novamente.",
                LocalDateTime.now()
        );

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);

    }

    @ExceptionHandler(AnoModeloInvalidoException.class)
    public ResponseEntity<ApiErrorResponse> handleAnoModeloInvalidoException(AnoModeloInvalidoException ex) {

        ApiErrorResponse error = new ApiErrorResponse(
                HttpStatus.BAD_REQUEST.value(),
                ex.getMessage(),
                LocalDateTime.now()
        );

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);

    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiValidationErrorResponse> handleMethodArgumentNotValidException(MethodArgumentNotValidException ex) {

        Map<String, String> errors = new HashMap<>();

        ex.getBindingResult().getFieldErrors().forEach((error) -> {
            String nomeCampo = error.getField();
            String mensagemErro = error.getDefaultMessage();

            errors.put(nomeCampo, mensagemErro);
        });

        ApiValidationErrorResponse errorResponse = new ApiValidationErrorResponse(
                HttpStatus.BAD_REQUEST.value(),
                errors,
                LocalDateTime.now()
        );

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorResponse);

    }

    @ExceptionHandler(QuilometragemInvalidaException.class)
    public ResponseEntity<ApiErrorResponse> handleQuilometragemInvalidaException(QuilometragemInvalidaException ex) {

        ApiErrorResponse error = new ApiErrorResponse(
                HttpStatus.BAD_REQUEST.value(),
                ex.getMessage(),
                LocalDateTime.now()
        );

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
    }

}
