package com.escola.exception.account.deposit;

public class DepositRequiredException
        extends RuntimeException {

    public DepositRequiredException(
            String message) {

        super(message);
    }
}
