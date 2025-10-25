package com.gage.security.exception;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;

@Getter
@RequiredArgsConstructor
public class CustomAuthException extends RuntimeException {

    private final HttpStatus status;

    public CustomAuthException(String message, HttpStatus status) {
        super(message);
        this.status = status;
    }

}
