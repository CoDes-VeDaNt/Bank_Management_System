package com.securebank.service;

import com.securebank.config.AppConfig;
import com.securebank.dao.AccountDao;
import com.securebank.dao.CustomerDao;
import com.securebank.security.PinHasher;

import java.sql.Connection;
import java.sql.DriverManager;
import java.security.SecureRandom;
import java.util.UUID;

public class OnboardingService {
    public static class Result {
        private final String applicationNo;
        private final String accountNumber;
        private final String cardNumber;
        private final String pin;

        public Result(String applicationNo, String accountNumber, String cardNumber, String pin) {
            this.applicationNo = applicationNo;
            this.accountNumber = accountNumber;
            this.cardNumber = cardNumber;
            this.pin = pin;
        }

        public String getApplicationNo() { return applicationNo; }
        public String getAccountNumber() { return accountNumber; }
        public String getCardNumber() { return cardNumber; }
        public String getPin() { return pin; }
    }

    private final CustomerDao customerDao = new CustomerDao();
    private final AccountDao accountDao = new AccountDao();
    private final SecureRandom random = new SecureRandom();

    public Result createAccount(String name, String father, String dob, String gender,
                                String email, String marital, String address, String city,
                                String state, String pincode, String pan, String aadhaar,
                                String accountType) throws Exception {

        validate(name, pincode, pan, aadhaar);

        String application = "APP-" +
                UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        String accountNo = "AC" + randomDigits(12);
        String card = randomDigits(16);
        String pin = String.format("%04d", random.nextInt(10000));

        try (Connection c = DriverManager.getConnection(AppConfig.DB_URL)) {
            c.setAutoCommit(false);
            try {
                long customerId = customerDao.insert(
                        c, application, name, father, dob, gender, email, marital,
                        address, city, state, pincode, pan.toUpperCase(), aadhaar);

                accountDao.insert(
                        c, customerId, accountNo, accountType, card, PinHasher.hash(pin));

                c.commit();
                return new Result(application, accountNo, card, pin);
            } catch (Exception e) {
                c.rollback();
                throw e;
            }
        }
    }

    private void validate(String name, String pincode, String pan, String aadhaar) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Full name is required.");
        }
        if (pincode == null || !pincode.matches("\\d{6}")) {
            throw new IllegalArgumentException("Pincode must contain 6 digits.");
        }
        if (pan == null || !pan.matches("[A-Za-z]{5}\\d{4}[A-Za-z]")) {
            throw new IllegalArgumentException("PAN must look like ABCDE1234F.");
        }
        if (aadhaar == null || !aadhaar.matches("\\d{12}")) {
            throw new IllegalArgumentException("Aadhaar must contain 12 digits.");
        }
    }

    private String randomDigits(int length) {
        StringBuilder b = new StringBuilder();
        for (int i = 0; i < length; i++) {
            b.append(random.nextInt(10));
        }
        return b.toString();
    }
}
