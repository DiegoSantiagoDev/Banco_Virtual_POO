package com.escola.exception.balance;

public class InitialBalanceRequiredException
        extends RuntimeException {

    public InitialBalanceRequiredException(String message) {

        super(message);
    }
}