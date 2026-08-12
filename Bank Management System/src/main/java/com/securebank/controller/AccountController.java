package com.securebank.controller;

import com.securebank.model.Account;
import com.securebank.service.AccountService;

import java.math.BigDecimal;

public class AccountController {
    private final AccountService service = new AccountService();

    public Account refresh(long accountId) throws Exception {
        return service.refresh(accountId);
    }

    public String deposit(long accountId, BigDecimal amount) throws Exception {
        return service.deposit(accountId, amount);
    }

    public String withdraw(long accountId, BigDecimal amount, String channel) throws Exception {
        return service.withdraw(accountId, amount, channel);
    }

    public void changePin(long accountId, String current, String next) throws Exception {
        service.changePin(accountId, current, next);
    }
}
