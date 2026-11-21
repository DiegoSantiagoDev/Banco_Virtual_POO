package com.escola.service;

import com.escola.domain.User;
import com.escola.exception.user.balance.BalanceNotNullException;
import com.escola.exception.user.balance.InitialBalanceLimitException;
import com.escola.exception.user.balance.NegativeInitialBalanceException;
import com.escola.exception.user.name.NameAlreadyExistsException;
import com.escola.exception.user.name.NonExistentNameException;
import com.escola.repository.UserRepository;

import java.math.BigDecimal;

public class UserService {

    private static final BigDecimal MIN_INITIAL_BALANCE =
            BigDecimal.ZERO;

    private static final BigDecimal MAX_INITIAL_BALANCE =
            new BigDecimal("1000000");

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User createUser(
            String userName,
            BigDecimal initialBalance) {

        if (userName == null
                || userName.isBlank()) {

            throw new NonExistentNameException(
                    "o seu nome nao pode esta vazio!"
            );
        }

        if (userRepository.existsByName(userName)) {
            throw new NameAlreadyExistsException(
                    userName + " ja existe!"
            );
        }

        if (initialBalance == null) {
            throw new BalanceNotNullException(
                    "nao pode ser null"
            );
        }

        if (initialBalance.compareTo(MAX_INITIAL_BALANCE) > 0) {
            throw new InitialBalanceLimitException(
                    "saldo inicial nao pode ultrapassar R$ 1.000.000!"
            );
        }

        if (initialBalance.compareTo(MIN_INITIAL_BALANCE) < 0) {
            throw new NegativeInitialBalanceException(
                    "saldo inicial nao pode ser negativo!"
            );
        }

        User user = new User(userName, initialBalance);

        userRepository.save(user);

        return user;
    }
}