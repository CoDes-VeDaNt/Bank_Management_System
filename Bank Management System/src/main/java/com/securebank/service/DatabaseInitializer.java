package com.securebank.service;

import com.securebank.config.AppConfig;

import java.io.File;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public final class DatabaseInitializer {
    private DatabaseInitializer() {
    }

    public static void initialize() {
        try {
            Class.forName("org.sqlite.JDBC");
            File directory = new File(AppConfig.DB_DIRECTORY);
            if (!directory.exists() && !directory.mkdirs()) {
                throw new IllegalStateException("Could not create database directory.");
            }

            try (Connection connection = DriverManager.getConnection(AppConfig.DB_URL);
                 Statement statement = connection.createStatement()) {

                statement.execute("PRAGMA foreign_keys = ON");

                statement.executeUpdate(
                    "CREATE TABLE IF NOT EXISTS customers (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "application_no TEXT NOT NULL UNIQUE," +
                    "full_name TEXT NOT NULL," +
                    "father_name TEXT," +
                    "date_of_birth TEXT," +
                    "gender TEXT," +
                    "email TEXT," +
                    "marital_status TEXT," +
                    "address TEXT," +
                    "city TEXT," +
                    "state TEXT," +
                    "pincode TEXT," +
                    "pan TEXT," +
                    "aadhaar TEXT," +
                    "created_at TEXT NOT NULL)");

                statement.executeUpdate(
                    "CREATE TABLE IF NOT EXISTS accounts (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "customer_id INTEGER NOT NULL," +
                    "account_number TEXT NOT NULL UNIQUE," +
                    "account_type TEXT NOT NULL," +
                    "card_number TEXT NOT NULL UNIQUE," +
                    "pin_hash TEXT NOT NULL," +
                    "balance NUMERIC NOT NULL DEFAULT 0," +
                    "status TEXT NOT NULL DEFAULT 'ACTIVE'," +
                    "created_at TEXT NOT NULL," +
                    "FOREIGN KEY(customer_id) REFERENCES customers(id))");

                statement.executeUpdate(
                    "CREATE TABLE IF NOT EXISTS transactions (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "account_id INTEGER NOT NULL," +
                    "reference_no TEXT NOT NULL UNIQUE," +
                    "transaction_type TEXT NOT NULL," +
                    "amount NUMERIC NOT NULL," +
                    "balance_after NUMERIC NOT NULL," +
                    "description TEXT," +
                    "created_at TEXT NOT NULL," +
                    "FOREIGN KEY(account_id) REFERENCES accounts(id))");

                statement.executeUpdate(
                    "CREATE TABLE IF NOT EXISTS audit_logs (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "account_id INTEGER," +
                    "event_type TEXT NOT NULL," +
                    "details TEXT," +
                    "created_at TEXT NOT NULL," +
                    "FOREIGN KEY(account_id) REFERENCES accounts(id))");
            }
        } catch (Exception e) {
            throw new IllegalStateException("Database initialization failed: " + e.getMessage(), e);
        }
    }
}
