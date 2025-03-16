package com.gage.security.exception;

import com.gage.security.util.ErrorCode;
import lombok.Getter;
import lombok.Setter;
import org.springframework.http.HttpStatus;

@Getter
@Setter
public class AuthenticationServiceException extends RuntimeException {
    private final String code;
    private final HttpStatus status;

    public AuthenticationServiceException(ErrorCode errorCode) {
        super(errorCode.getMessage());
        this.code = errorCode.getCode();
        this.status = errorCode.getHttpStatus();

    }
}
