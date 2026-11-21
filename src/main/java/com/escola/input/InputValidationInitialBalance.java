package com.escola.input;

import com.escola.exception.user.balance.InitialBalanceRequiredException;
import com.escola.exception.user.balance.InvalidInitialBalanceFormatException;

import java.math.BigDecimal;

public class InputValidationInitialBalance {

    private InputValidationInitialBalance() {

    }

    public static BigDecimal parseInitialBalance(
            String initialBalanceInput) {

        if (initialBalanceInput == null
                || initialBalanceInput.isBlank()) {

            throw new InitialBalanceRequiredException(
                    "O saldo inicial e obrigatorio"
            );
        }

        try {
            return new BigDecimal(initialBalanceInput.trim());

        } catch (NumberFormatException e) {

            throw new InvalidInitialBalanceFormatException(
                    "O saldo inicial deve ser valido",
                    e
            );
        }
    }
}