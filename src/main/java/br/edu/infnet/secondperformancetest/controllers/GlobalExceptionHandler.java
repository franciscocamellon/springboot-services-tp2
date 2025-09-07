package br.edu.infnet.secondperformancetest.controllers;

import br.edu.infnet.secondperformancetest.services.TaskService;
import org.springframework.http.*;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;

import java.time.OffsetDateTime;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(TaskService.ResourceNotFound.class)
    public ResponseEntity<?> handleNotFound(TaskService.ResourceNotFound exception) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(problem(404, exception.getMessage()));
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<?> handleValidation(MethodArgumentNotValidException exception) {
        var msg = exception.getBindingResult().getFieldErrors().stream()
                .map(f -> f.getField()+": "+f.getDefaultMessage()).toList();
        return ResponseEntity.badRequest().body(problem(400, "Validation error", Map.of("errors", msg)));
    }

    @ExceptionHandler(HttpRequestMethodNotSupportedException.class)
    public ResponseEntity<?> handleMethodNotAllowed(HttpRequestMethodNotSupportedException exception) {
        return ResponseEntity.status(HttpStatus.METHOD_NOT_ALLOWED)
                .header(HttpHeaders.ALLOW, String.join(", ", exception.getSupportedMethods()))
                .body(problem(405, "Method not allowed"));
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<?> handleGeneric(Exception exception) {
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(problem(500, "Unexpected error"));
    }

    private Map<String,Object> problem(int status, String title) {
        return problem(status, title, Map.of());
    }
    private Map<String,Object> problem(int status, String title, Map<String,Object> extra) {
        return new java.util.LinkedHashMap<>() {{
            put("timestamp", OffsetDateTime.now().toString());
            put("status", status);
            put("title", title);
            putAll(extra);
        }};
    }
}
