package com.ogulcan.notely.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_FOUND)
public class ResourceNotFoundException extends RuntimeException {

    // This annotation ensures that when this exception is thrown,
    // Spring automatically returns a 404 NOT_FOUND HTTP status code.

    public ResourceNotFoundException(String message) {
        super(message);
    }

}
