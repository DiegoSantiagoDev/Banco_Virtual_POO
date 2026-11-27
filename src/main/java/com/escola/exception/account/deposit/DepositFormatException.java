package com.escola.exception.account.deposit;

public class DepositFormatException
        extends RuntimeException {

    public DepositFormatException(
            String message,
            Throwable cause) {

        super(message, cause);
    }
}
