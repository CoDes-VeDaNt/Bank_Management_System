package com.securebank.dao;

import com.securebank.config.AppConfig;
import com.securebank.model.Customer;

import java.sql.*;

public class CustomerDao {

    private Connection connect() throws SQLException {
        return DriverManager.getConnection(AppConfig.DB_URL);
    }

    public long insert(Connection c, String applicationNo, String fullName, String father,
                       String dob, String gender, String email, String marital,
                       String address, String city, String state, String pincode,
                       String pan, String aadhaar) throws SQLException {
        String sql = "INSERT INTO customers(application_no,full_name,father_name,date_of_birth," +
                     "gender,email,marital_status,address,city,state,pincode,pan,aadhaar,created_at) " +
                     "VALUES(?,?,?,?,?,?,?,?,?,?,?,?,?,datetime('now'))";
        try (PreparedStatement p = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            p.setString(1, applicationNo);
            p.setString(2, fullName);
            p.setString(3, father);
            p.setString(4, dob);
            p.setString(5, gender);
            p.setString(6, email);
            p.setString(7, marital);
            p.setString(8, address);
            p.setString(9, city);
            p.setString(10, state);
            p.setString(11, pincode);
            p.setString(12, pan);
            p.setString(13, aadhaar);
            p.executeUpdate();
            try (ResultSet keys = p.getGeneratedKeys()) {
                if (!keys.next()) throw new SQLException("Customer ID was not generated.");
                return keys.getLong(1);
            }
        }
    }

    public Customer findById(long id) throws SQLException {
        String sql = "SELECT id,application_no,full_name,email FROM customers WHERE id=?";
        try (Connection c = connect(); PreparedStatement p = c.prepareStatement(sql)) {
            p.setLong(1, id);
            try (ResultSet r = p.executeQuery()) {
                return r.next() ? new Customer(
                        r.getLong("id"),
                        r.getString("application_no"),
                        r.getString("full_name"),
                        r.getString("email")) : null;
            }
        }
    }
}
