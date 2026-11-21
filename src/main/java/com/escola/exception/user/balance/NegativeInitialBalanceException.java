package com.escola.exception.user.balance;

public class NegativeInitialBalanceException
        extends RuntimeException {

    public NegativeInitialBalanceException(String message) {
        super(message);
    }
}
