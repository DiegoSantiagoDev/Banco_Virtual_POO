package com.escola.exception.user.balance;

public class InvalidInitialBalanceFormatException
        extends RuntimeException {

    public InvalidInitialBalanceFormatException(
            String message,
            Throwable cause) {

        super(message, cause);
    }
}