package com.junit.testing.exception;

public class CustomerExistsException extends RuntimeException{
    public CustomerExistsException(String message) {
        super(message);
    }
}
