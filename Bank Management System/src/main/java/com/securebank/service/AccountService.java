package com.securebank.service;

import com.securebank.config.AppConfig;
import com.securebank.dao.AccountDao;
import com.securebank.dao.AuditDao;
import com.securebank.dao.TransactionDao;
import com.securebank.model.Account;
import com.securebank.security.PinHasher;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.sql.Connection;
import java.sql.DriverManager;
import java.util.UUID;

public class AccountService {
    private static final BigDecimal MAX_ATM_WITHDRAWAL = new BigDecimal("10000.00");

    private final AccountDao accountDao = new AccountDao();
    private final TransactionDao transactionDao = new TransactionDao();
    private final AuditDao auditDao = new AuditDao();

    public Account refresh(long accountId) throws Exception {
        return accountDao.findById(accountId);
    }

    public String deposit(long accountId, BigDecimal amount) throws Exception {
        amount = normalize(amount);
        validatePositive(amount);

        try (Connection c = DriverManager.getConnection(AppConfig.DB_URL)) {
            c.setAutoCommit(false);
            try {
                Account account = accountDao.findForUpdate(c, accountId);
                ensureActive(account);

                BigDecimal newBalance = account.getBalance().add(amount);
                accountDao.updateBalance(c, accountId, newBalance);

                String ref = reference();
                transactionDao.insert(c, accountId, ref, "DEPOSIT", amount, newBalance, "Cash deposit");
                auditDao.log(c, accountId, "DEPOSIT", ref);

                c.commit();
                return ref;
            } catch (Exception e) {
                c.rollback();
                throw e;
            }
        }
    }

    public String withdraw(long accountId, BigDecimal amount, String channel) throws Exception {
        amount = normalize(amount);
        validatePositive(amount);

        if (amount.compareTo(MAX_ATM_WITHDRAWAL) > 0) {
            throw new IllegalArgumentException("Maximum ATM withdrawal is ₹10,000 per transaction.");
        }

        try (Connection c = DriverManager.getConnection(AppConfig.DB_URL)) {
            c.setAutoCommit(false);
            try {
                Account account = accountDao.findForUpdate(c, accountId);
                ensureActive(account);

                if (account.getBalance().compareTo(amount) < 0) {
                    throw new IllegalArgumentException("Insufficient balance.");
                }

                BigDecimal newBalance = account.getBalance().subtract(amount);
                accountDao.updateBalance(c, accountId, newBalance);

                String ref = reference();
                transactionDao.insert(c, accountId, ref, "WITHDRAWAL",
                        amount, newBalance, channel);
                auditDao.log(c, accountId, "WITHDRAWAL", ref);

                c.commit();
                return ref;
            } catch (Exception e) {
                c.rollback();
                throw e;
            }
        }
    }

    public void changePin(long accountId, String currentPin, String newPin) throws Exception {
        if (!validPin(currentPin) || !validPin(newPin)) {
            throw new IllegalArgumentException("PIN must contain exactly 4 digits.");
        }
        if (currentPin.equals(newPin)) {
            throw new IllegalArgumentException("New PIN must be different.");
        }

        String currentHash = accountDao.getPinHash(accountId);
        if (!PinHasher.verify(currentPin, currentHash)) {
            throw new IllegalArgumentException("Current PIN is incorrect.");
        }

        accountDao.updatePin(accountId, PinHasher.hash(newPin));

        try (Connection c = DriverManager.getConnection(AppConfig.DB_URL)) {
            auditDao.log(c, accountId, "PIN_CHANGED", "PIN updated");
        }
    }

    private void validatePositive(BigDecimal amount) {
        if (amount.compareTo(new BigDecimal("1.00")) < 0) {
            throw new IllegalArgumentException("Amount must be at least ₹1.");
        }
    }

    private BigDecimal normalize(BigDecimal amount) {
        if (amount == null) throw new IllegalArgumentException("Enter an amount.");
        return amount.setScale(2, RoundingMode.HALF_UP);
    }

    private boolean validPin(String pin) {
        return pin != null && pin.matches("\\d{4}");
    }

    private void ensureActive(Account account) {
        if (account == null) throw new IllegalArgumentException("Account not found.");
        if (!"ACTIVE".equals(account.getStatus())) {
            throw new IllegalArgumentException("Account is not active.");
        }
    }

    private String reference() {
        return "TXN-" + UUID.randomUUID().toString()
                .replace("-", "").substring(0, 20).toUpperCase();
    }
}
