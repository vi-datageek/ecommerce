package com.example.ecommerceapp.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<Map<String, Object>>
    handleResourceNotFoundException(
            ResourceNotFoundException ex) {

        Map<String, Object> errorResponse =
                new HashMap<>();

        errorResponse.put("message", ex.getMessage());

        errorResponse.put("status", 404);

        errorResponse.put("timestamp",
                LocalDateTime.now());

        return new ResponseEntity<>(
                errorResponse,
                HttpStatus.NOT_FOUND);

    }

    @ExceptionHandler(DuplicateResourceException.class)
    public ResponseEntity<Map<String, Object>>
    handleDuplicateResourceException(
            DuplicateResourceException ex) {

        Map<String, Object> errorResponse =
                new HashMap<>();

        errorResponse.put("message", ex.getMessage());

        errorResponse.put("status", 409);

        errorResponse.put("timestamp",
                LocalDateTime.now());

        return new ResponseEntity<>(
                errorResponse,
                HttpStatus.CONFLICT);

    }

    @ExceptionHandler(InsufficientStockException.class)
    public ResponseEntity<Map<String, Object>>
    handleInsufficientStockException(
            InsufficientStockException ex) {

        Map<String, Object> errorResponse =
                new HashMap<>();

        errorResponse.put("message", ex.getMessage());

        errorResponse.put("status", 400);

        errorResponse.put("timestamp",
                LocalDateTime.now());

        return new ResponseEntity<>(
                errorResponse,
                HttpStatus.BAD_REQUEST);

    }

    @ExceptionHandler(InvalidInputException.class)
    public ResponseEntity<Map<String, Object>>
    handleInvalidInputException(
            InvalidInputException ex) {

        Map<String, Object> errorResponse =
                new HashMap<>();

        errorResponse.put("message", ex.getMessage());

        errorResponse.put("status", 400);

        errorResponse.put("timestamp",
                LocalDateTime.now());

        return new ResponseEntity<>(
                errorResponse,
                HttpStatus.BAD_REQUEST);

    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, Object>>
    handleGenericException(Exception ex) {

        Map<String, Object> errorResponse =
                new HashMap<>();

        errorResponse.put("message",
                "Something went wrong");

        errorResponse.put("status", 500);

        errorResponse.put("timestamp",
                LocalDateTime.now());

        return new ResponseEntity<>(
                errorResponse,
                HttpStatus.INTERNAL_SERVER_ERROR);

    }

}