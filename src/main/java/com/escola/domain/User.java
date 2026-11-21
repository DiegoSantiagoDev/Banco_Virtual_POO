package com.escola.domain;

import com.escola.exception.user.balance.BalanceNotNullException;
import com.escola.exception.user.balance.NegativeInitialBalanceException;
import com.escola.exception.user.name.InvalidNameSizeException;
import com.escola.exception.user.name.NonExistentNameException;

import java.math.BigDecimal;

public class User {

    private String userName;
    private BigDecimal balance;

    public User(String userName,
                BigDecimal balance) {

        setUserName(userName);
        setBalance(balance);
    }

    public String getUserName() {
        return userName;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public void setUserName(String userName) {

        if (userName == null
                || userName.isBlank()) {

            throw new NonExistentNameException(
                    "nao pode esta vazio!"
            );
        }
        userName = userName.trim();

        if (userName.length() < 3
                || userName.length() > 100) {

            throw new InvalidNameSizeException(
                    "tamanho invalido!"
            );
        }

        this.userName = userName;
    }

    public void setBalance(BigDecimal balance) {

        if (balance == null) {
            throw new BalanceNotNullException(
                    "nao pode ser null"
            );
        }

        if (balance.compareTo(BigDecimal.ZERO) < 0) {
            throw new NegativeInitialBalanceException(
                    "nao pode ser negativo!"
            );
        }

        this.balance = balance;
    }
}