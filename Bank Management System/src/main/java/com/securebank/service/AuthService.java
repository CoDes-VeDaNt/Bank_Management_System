package com.securebank.service;

import com.securebank.config.AppConfig;
import com.securebank.dao.AccountDao;
import com.securebank.dao.AuditDao;
import com.securebank.dao.CustomerDao;
import com.securebank.model.Account;
import com.securebank.model.Customer;
import com.securebank.model.Session;
import com.securebank.security.PinHasher;

import java.sql.Connection;
import java.sql.DriverManager;

public class AuthService {
    private final AccountDao accountDao = new AccountDao();
    private final CustomerDao customerDao = new CustomerDao();
    private final AuditDao auditDao = new AuditDao();

    public Session login(String card, String pin) throws Exception {
        if (card == null || !card.matches("\\d{16}")) return null;
        if (pin == null || !pin.matches("\\d{4}")) return null;

        Account account = accountDao.findByCard(card);
        if (account == null || !"ACTIVE".equals(account.getStatus())) return null;

        String storedHash = accountDao.getPinHash(account.getId());
        if (!PinHasher.verify(pin, storedHash)) return null;

        Customer customer = customerDao.findById(account.getCustomerId());

        try (Connection c = DriverManager.getConnection(AppConfig.DB_URL)) {
            auditDao.log(c, account.getId(), "LOGIN_SUCCESS", "Successful authentication");
        }

        return new Session(customer, account);
    }
}
