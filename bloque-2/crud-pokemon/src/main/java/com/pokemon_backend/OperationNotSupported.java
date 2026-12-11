package com.pokemon_backend;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(value= HttpStatus.BAD_REQUEST)
public class OperationNotSupported extends RuntimeException {
    public OperationNotSupported(String operation) {
        super("Operation not supported " + operation);
    }

}
