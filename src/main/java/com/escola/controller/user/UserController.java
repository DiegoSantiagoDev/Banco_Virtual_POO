package com.escola.controller.user;

import com.escola.domain.user.User;
import com.escola.exception.balance.BalanceNotNullException;
import com.escola.exception.balance.InitialBalanceLimitException;
import com.escola.exception.balance.InitialBalanceRequiredException;
import com.escola.exception.balance.InvalidInitialBalanceFormatException;
import com.escola.exception.balance.NegativeInitialBalanceException;
import com.escola.exception.user.name.InvalidNameSizeException;
import com.escola.exception.user.name.NameAlreadyExistsException;
import com.escola.exception.user.name.NonExistentNameException;
import com.escola.input.user.InputValidationInitialBalance;
import com.escola.service.user.UserService;

import java.math.BigDecimal;
import java.util.Scanner;

public class UserController {

    private final UserService userService;
    private final Scanner scanner;

    public UserController(
            UserService userService,
            Scanner scanner) {

        this.userService = userService;
        this.scanner = scanner;
    }

    public void createUser() {

        try {
            System.out.print("Digite seu nome: ");
            String userName = scanner.nextLine();

            System.out.print("Digite o saldo inicial: ");
            String initialBalanceInput = scanner.nextLine().trim();

            BigDecimal initialBalance =
                    InputValidationInitialBalance.parseInitialBalance(
                            initialBalanceInput
                    );

            User user = userService.createUser(userName, initialBalance);

            System.out.println("Usuário cadastrado com sucesso!");
            System.out.println("Nome: " + user.getUserName());
            System.out.println("Saldo: " + user.getBalance());

        } catch (InvalidNameSizeException |
                 NonExistentNameException |
                 NameAlreadyExistsException e) {

            System.out.println("Erro no nome: " + e.getMessage());

        } catch (InvalidInitialBalanceFormatException |
                 InitialBalanceRequiredException |
                 InitialBalanceLimitException |
                 NegativeInitialBalanceException |
                 BalanceNotNullException e) {

            System.out.println("Erro no saldo: " + e.getMessage());
        }
    }
}