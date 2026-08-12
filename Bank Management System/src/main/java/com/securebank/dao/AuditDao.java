package com.securebank.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class AuditDao {
    public void log(Connection c, Long accountId, String event, String details) throws SQLException {
        String sql = "INSERT INTO audit_logs(account_id,event_type,details,created_at) " +
                     "VALUES(?,?,?,datetime('now'))";
        try (PreparedStatement p = c.prepareStatement(sql)) {
            if (accountId == null) p.setNull(1, java.sql.Types.INTEGER);
            else p.setLong(1, accountId);
            p.setString(2, event);
            p.setString(3, details);
            p.executeUpdate();
        }
    }
}
