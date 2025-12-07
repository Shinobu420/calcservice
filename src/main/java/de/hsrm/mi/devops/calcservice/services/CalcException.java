package de.hsrm.mi.devops.calcservice.services;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.BAD_REQUEST)
public class CalcException extends RuntimeException {
    public CalcException(String message) {
        super(message);
    }
}