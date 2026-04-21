package com.sebastiankline.company_portal.exception;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

// Makes error codes easily readable - global Spring file
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<String> handleValidationErrors(MethodArgumentNotValidException ex) {
        if (ex.getBindingResult().getFieldError() != null) {
            return ResponseEntity.badRequest().body(ex.getBindingResult().getFieldError().getDefaultMessage());
        }
        return ResponseEntity.badRequest().body("Validation Error");
    }
}
