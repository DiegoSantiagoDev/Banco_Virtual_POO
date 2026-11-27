package com.escola.exception.account.deposit;

public class DepositNotNullException
        extends RuntimeException {

    public DepositNotNullException(
            String message) {

        super(message);
    }
}