package com.rcoem.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(
            InvalidFlightException.class)

    @ResponseStatus(
            HttpStatus.BAD_REQUEST)

    public String handleFlightException(
            InvalidFlightException ex) {

        return ex.getMessage();
    }

}