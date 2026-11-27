package com.escola.exception.account.deposit;

public class DepositLimitException
        extends RuntimeException{

    public DepositLimitException(
            String message) {

        super(message);
    }
}
