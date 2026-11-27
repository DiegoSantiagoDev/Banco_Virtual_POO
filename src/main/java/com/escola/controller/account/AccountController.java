package com.escola.controller.account;

import com.escola.exception.account.deposit.DepositFormatException;
import com.escola.exception.account.deposit.DepositRequiredException;
import com.escola.input.account.InputValidationDeposit;
import com.escola.service.account.AccountService;

import java.math.BigDecimal;
import java.util.Scanner;

public class AccountController {

    private final AccountService accountService;
    private final Scanner scanner;

    public AccountController(
            AccountService accountService,
            Scanner scanner) {

        this.accountService = accountService;
        this.scanner = scanner;
    }

    public void deposit() {

        try {
            System.out.println("Quanto voce que depositar: ");
            String inputDeposit = scanner.nextLine();

            BigDecimal deposit =
                    InputValidationDeposit.parseDeposit(
                            inputDeposit
                    );

        } catch (DepositFormatException |
                DepositRequiredException e) {

            System.out.println("Erro no deposito: " + e.getMessage());
        }
    }
}