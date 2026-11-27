package com.escola.input.account;

import com.escola.exception.account.deposit.DepositFormatException;
import com.escola.exception.account.deposit.DepositRequiredException;

import java.math.BigDecimal;

public class InputValidationDeposit {

    private InputValidationDeposit() {
    }

    public static BigDecimal parseDeposit(
            String inputDeposit) {

        if (inputDeposit == null
                || inputDeposit.isBlank()) {

            throw new DepositRequiredException(
                    "É obrigatório informar um valor para o depósito."
            );
        }

        try {
            return new BigDecimal(inputDeposit.trim());

        } catch (NumberFormatException e) {

            throw new DepositFormatException("O valor do depósito deve ser um número válido.",
                    e);
        }
    }
}
