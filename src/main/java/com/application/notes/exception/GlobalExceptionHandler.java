/**
 * author @bhupendrasambare
 * Date   :25/02/26
 * Time   :8:45 pm
 * Project:notes
 **/
package com.application.notes.exception;

import com.application.notes.dto.ApiResponse;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import org.springframework.context.support.DefaultMessageSourceResolvable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingRequestHeaderException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.stream.Collectors;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponse<Object>> handleBodyValidation(MethodArgumentNotValidException ex) {

        String message = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(DefaultMessageSourceResolvable::getDefaultMessage)
                .collect(Collectors.joining(", "));

        return ResponseEntity.badRequest().body(
                ApiResponse.builder()
                        .errorCode("VALIDATION_ERROR")
                        .message(message)
                        .data(null)
                        .success(false)
                        .build()
        );
    }

    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<ApiResponse<Object>> handleParamValidation(ConstraintViolationException ex) {

        String message = ex.getConstraintViolations()
                .stream()
                .map(ConstraintViolation::getMessage)
                .collect(Collectors.joining(", "));

        return ResponseEntity.badRequest().body(
                ApiResponse.builder()
                        .errorCode("VALIDATION_ERROR")
                        .message(message)
                        .data(null)
                        .success(false)
                        .build()
        );
    }

    @ExceptionHandler(MissingRequestHeaderException.class)
    public ResponseEntity<ApiResponse<Object>> handleMissingHeader(MissingRequestHeaderException ex) {

        return ResponseEntity.badRequest().body(
                ApiResponse.builder()
                        .errorCode("MISSING_HEADER")
                        .message(ex.getHeaderName() + " header is required")
                        .data(null)
                        .success(false)
                        .build()
        );
    }

    @ExceptionHandler(BaseException.class)
    public ResponseEntity<ApiResponse<Object>> handleCustom(BaseException ex) {

        return ResponseEntity.badRequest().body(
                ApiResponse.builder()
                        .errorCode(ex.getErrorCode().getCode())
                        .message(ex.getMessage())
                        .data(null)
                        .success(false)
                        .build()
        );
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse<Object>> handleGeneric(Exception ex) {

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(
                ApiResponse.builder()
                        .errorCode("INTERNAL_ERROR")
                        .message("Unexpected error occurred")
                        .data(null)
                        .success(false)
                        .build()
        );
    }
}
