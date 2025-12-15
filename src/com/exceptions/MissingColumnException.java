package com.exceptions;

public class MissingColumnException extends Exception {
    public MissingColumnException(String message) {
        super(message);
    }
}
