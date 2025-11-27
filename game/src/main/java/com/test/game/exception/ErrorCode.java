package com.test.game.exception;

import lombok.Getter;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;

@Getter
public enum ErrorCode {
    USER_NOT_EXISTED(1002, "User Not Existed", HttpStatus.NOT_FOUND),
    UNAUTHENTICATED(1003, "Unauthenticated", HttpStatus.UNAUTHORIZED),
    USERNAME_ALREADY_TAKEN(1004, "Username is already taken", HttpStatus.BAD_REQUEST),
    EMAIL_ALREADY_REGISTERED(1005, "Email is already registered", HttpStatus.BAD_REQUEST),
    UNAUTHORIZED(1006, "Unauthorized: Token expired or invalid", HttpStatus.FORBIDDEN),
    OUT_OF_TURNS(1007, "You have run out of turns!", HttpStatus.BAD_REQUEST),
    INVALID_INPUT(1008, "Invalid Input", HttpStatus.BAD_REQUEST),
    ;

    private final int code;
    private final String message;
    private final HttpStatusCode httpStatusCode;

    ErrorCode(int code, String message, HttpStatusCode httpStatusCode) {
        this.code = code;
        this.message = message;
        this.httpStatusCode = httpStatusCode;
    }
}