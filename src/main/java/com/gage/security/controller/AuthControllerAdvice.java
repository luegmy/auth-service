package com.gage.security.controller;

import com.gage.security.exception.CustomAuthException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;


@RestControllerAdvice
public class AuthControllerAdvice {

    @ExceptionHandler(CustomAuthException.class)
    public ResponseEntity<Map<String, Object>> handleAuthException(CustomAuthException ex) {
        Map<String, Object> body = new HashMap<>();
        body.put("error", "Autenticación fallida");
        body.put("message", ex.getMessage());
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(body);
    }
}
