package com.example.cashcard.exception;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(CashCardNotFoundException.class)
    public ResponseEntity<Map<String, Object>>
    handleNotFound(CashCardNotFoundException ex) {

        Map<String, Object> body = Map.of(
            "timestamp", LocalDateTime.now(),
            "status", 404,
            "error", "Not Found",
            "message", ex.getMessage()
        );

        return ResponseEntity
                .status(404)
                .body(body);
    }
}