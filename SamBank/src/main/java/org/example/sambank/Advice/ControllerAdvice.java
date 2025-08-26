package org.example.sambank.Advice;

import jakarta.validation.ConstraintViolationException;
import org.example.sambank.Api.ApiException;
import org.example.sambank.Api.ApiResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.sql.SQLIntegrityConstraintViolationException;

@org.springframework.web.bind.annotation.ControllerAdvice
public class ControllerAdvice {

    @ExceptionHandler(value = SQLIntegrityConstraintViolationException.class)
    public ResponseEntity<ApiResponse> sQLIntegrityConstraintViolationException (SQLIntegrityConstraintViolationException sQLIntegrityConstraintViolationException){
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse(sQLIntegrityConstraintViolationException.getMessage()));
    }

    @ExceptionHandler(value = MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponse> MethodArgumentNotValidException (MethodArgumentNotValidException MethodArgumentNotValidException){
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse(MethodArgumentNotValidException.getFieldError().getDefaultMessage()));
    }

    @ExceptionHandler(value = ConstraintViolationException.class)
    public ResponseEntity<ApiResponse> ConstraintViolationException (ConstraintViolationException ConstraintViolationException){
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse(ConstraintViolationException.getMessage()));
    }

    @ExceptionHandler(value = ApiException.class)
    public ResponseEntity<ApiResponse> ApiException (ApiException ApiException){
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse(ApiException.getMessage()));
    }

}
