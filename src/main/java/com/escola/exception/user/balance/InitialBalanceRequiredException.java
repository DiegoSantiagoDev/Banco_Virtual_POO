package com.escola.exception.user.balance;

public class InitialBalanceRequiredException
        extends RuntimeException {

    public InitialBalanceRequiredException(String message) {
        super(message);
    }
}