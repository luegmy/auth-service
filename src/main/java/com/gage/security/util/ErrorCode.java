package com.gage.security.util;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
@AllArgsConstructor
public enum ErrorCode {
    USER_NOT_FOUND("BD.02.01", "No found user",HttpStatus.NOT_FOUND),
    AUTHENTICATION_INVALID("SS.02.01","Bad credentials",HttpStatus.UNAUTHORIZED);

    private final String code;
    private final String message;
    private final HttpStatus httpStatus;

}

