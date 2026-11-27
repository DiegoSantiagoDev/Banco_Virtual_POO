package com.escola.exception.user.name;

public class NameAlreadyExistsException
        extends RuntimeException {

    public NameAlreadyExistsException(
            String message) {

        super(message);
    }
}
