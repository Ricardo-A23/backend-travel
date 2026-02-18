package org.practica.travel.domain.exception;

public class InvalidArgumentException extends RuntimeException {
    public InvalidArgumentException(Object value) {
        super("Invalid argument: " + value.toString());
    }
}
