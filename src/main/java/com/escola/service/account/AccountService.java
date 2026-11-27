package com.escola.service.account;

import com.escola.domain.user.User;
import com.escola.exception.account.deposit.DepositLimitException;
import com.escola.exception.account.deposit.DepositNotNullException;
import com.escola.exception.account.deposit.NegativeDepositException;

import java.math.BigDecimal;

public class AccountService {

    private static final BigDecimal MIN_INITIAL_DEPOSIT =
            BigDecimal.ZERO;

    private static final BigDecimal MAX_INITIAL_DEPOSIT =
            new BigDecimal("150000");

    private final User user;
    public AccountService(User user) {
        this.user = user;;
    }

    public void deposit(BigDecimal deposit) {

        if (deposit == null) {
            throw new DepositNotNullException(
                    "nao pode ser null!"
            );
        }

        if (deposit.compareTo(MIN_INITIAL_DEPOSIT) < 0) {
            throw new NegativeDepositException(
                    "o deposito nao pode ser negativo!"
            );
        }

        if (deposit.compareTo(MAX_INITIAL_DEPOSIT) > 0) {
            throw new DepositLimitException(
                    "voce so pode depositar no maximo (150.000) por dia!"
            );
        }

    }
}
