package com.escola.exception.user.name;

public class NonExistentNameException extends
        RuntimeException {

    public NonExistentNameException(
            String message) {

        super(message);
    }
}