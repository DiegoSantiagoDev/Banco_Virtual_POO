package com.escola.exception.balance;

public class NegativeInitialBalanceException
        extends RuntimeException {

    public NegativeInitialBalanceException(String message) {

        super(message);
    }
}
