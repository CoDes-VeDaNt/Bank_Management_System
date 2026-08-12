package com.securebank.dao;

import com.securebank.config.AppConfig;
import com.securebank.model.BankTransaction;

import java.math.BigDecimal;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TransactionDao {

    public void insert(Connection c, long accountId, String ref, String type,
                       BigDecimal amount, BigDecimal balanceAfter, String description)
            throws SQLException {
        String sql = "INSERT INTO transactions(account_id,reference_no,transaction_type," +
                     "amount,balance_after,description,created_at) VALUES(?,?,?,?,?,?,datetime('now'))";
        try (PreparedStatement p = c.prepareStatement(sql)) {
            p.setLong(1, accountId);
            p.setString(2, ref);
            p.setString(3, type);
            p.setBigDecimal(4, amount);
            p.setBigDecimal(5, balanceAfter);
            p.setString(6, description);
            p.executeUpdate();
        }
    }

    public List<BankTransaction> latest(long accountId, int limit) throws SQLException {
        List<BankTransaction> list = new ArrayList<BankTransaction>();
        String sql = "SELECT id,reference_no,transaction_type,amount,balance_after,description,created_at " +
                     "FROM transactions WHERE account_id=? ORDER BY id DESC LIMIT ?";
        try (Connection c = DriverManager.getConnection(AppConfig.DB_URL);
             PreparedStatement p = c.prepareStatement(sql)) {
            p.setLong(1, accountId);
            p.setInt(2, limit);
            try (ResultSet r = p.executeQuery()) {
                while (r.next()) {
                    list.add(new BankTransaction(
                            r.getLong("id"),
                            r.getString("reference_no"),
                            r.getString("transaction_type"),
                            r.getBigDecimal("amount"),
                            r.getBigDecimal("balance_after"),
                            r.getString("description"),
                            r.getString("created_at")));
                }
            }
        }
        return list;
    }
}
