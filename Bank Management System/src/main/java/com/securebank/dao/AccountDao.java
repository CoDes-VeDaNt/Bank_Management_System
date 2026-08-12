package com.securebank.dao;

import com.securebank.config.AppConfig;
import com.securebank.model.Account;

import java.math.BigDecimal;
import java.sql.*;

public class AccountDao {

    private Connection connect() throws SQLException {
        return DriverManager.getConnection(AppConfig.DB_URL);
    }

    public Account findByCard(String card) throws SQLException {
        String sql = "SELECT id,customer_id,account_number,account_type,card_number,balance,status " +
                     "FROM accounts WHERE card_number=?";
        try (Connection c = connect(); PreparedStatement p = c.prepareStatement(sql)) {
            p.setString(1, card);
            try (ResultSet r = p.executeQuery()) {
                return r.next() ? map(r) : null;
            }
        }
    }

    public Account findById(long id) throws SQLException {
        String sql = "SELECT id,customer_id,account_number,account_type,card_number,balance,status " +
                     "FROM accounts WHERE id=?";
        try (Connection c = connect(); PreparedStatement p = c.prepareStatement(sql)) {
            p.setLong(1, id);
            try (ResultSet r = p.executeQuery()) {
                return r.next() ? map(r) : null;
            }
        }
    }

    public String getPinHash(long accountId) throws SQLException {
        try (Connection c = connect();
             PreparedStatement p = c.prepareStatement("SELECT pin_hash FROM accounts WHERE id=?")) {
            p.setLong(1, accountId);
            try (ResultSet r = p.executeQuery()) {
                return r.next() ? r.getString(1) : null;
            }
        }
    }

    public void updatePin(long accountId, String hash) throws SQLException {
        try (Connection c = connect();
             PreparedStatement p = c.prepareStatement("UPDATE accounts SET pin_hash=? WHERE id=?")) {
            p.setString(1, hash);
            p.setLong(2, accountId);
            p.executeUpdate();
        }
    }

    public long insert(Connection c, long customerId, String accountNo, String type,
                       String card, String pinHash) throws SQLException {
        String sql = "INSERT INTO accounts(customer_id,account_number,account_type,card_number,pin_hash,created_at) " +
                     "VALUES(?,?,?,?,?,datetime('now'))";
        try (PreparedStatement p = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            p.setLong(1, customerId);
            p.setString(2, accountNo);
            p.setString(3, type);
            p.setString(4, card);
            p.setString(5, pinHash);
            p.executeUpdate();
            try (ResultSet keys = p.getGeneratedKeys()) {
                if (!keys.next()) throw new SQLException("Account ID was not generated.");
                return keys.getLong(1);
            }
        }
    }

    public Account findForUpdate(Connection c, long id) throws SQLException {
        String sql = "SELECT id,customer_id,account_number,account_type,card_number,balance,status " +
                     "FROM accounts WHERE id=?";
        try (PreparedStatement p = c.prepareStatement(sql)) {
            p.setLong(1, id);
            try (ResultSet r = p.executeQuery()) {
                return r.next() ? map(r) : null;
            }
        }
    }

    public void updateBalance(Connection c, long id, BigDecimal balance) throws SQLException {
        try (PreparedStatement p = c.prepareStatement("UPDATE accounts SET balance=? WHERE id=?")) {
            p.setBigDecimal(1, balance);
            p.setLong(2, id);
            p.executeUpdate();
        }
    }

    private Account map(ResultSet r) throws SQLException {
        return new Account(
                r.getLong("id"),
                r.getLong("customer_id"),
                r.getString("account_number"),
                r.getString("account_type"),
                r.getString("card_number"),
                r.getBigDecimal("balance"),
                r.getString("status"));
    }
}
