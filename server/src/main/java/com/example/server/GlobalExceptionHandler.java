package com.example.server;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.server.ResponseStatusException;

@ControllerAdvice
public class GlobalExceptionHandler {
    // Handle the request body validation failed exceptions.
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Void> handleRequestValidateException(MethodArgumentNotValidException ex) {
        return ResponseEntity.badRequest().build();
    }

    // Handle the exceptions thrown in business logics,
    // which are all about the response status code.
    @ExceptionHandler(ResponseStatusException.class)
    public ResponseEntity<Void> handleResponsStatusException(ResponseStatusException ex) {
        var status = ex.getStatusCode();
        return ResponseEntity.status(status).build();
    }
}
