package com.securebank.model;

import java.math.BigDecimal;

public class Account {
    private long id;
    private long customerId;
    private String accountNumber;
    private String accountType;
    private String cardNumber;
    private BigDecimal balance;
    private String status;

    public Account(long id, long customerId, String accountNumber, String accountType,
                   String cardNumber, BigDecimal balance, String status) {
        this.id = id;
        this.customerId = customerId;
        this.accountNumber = accountNumber;
        this.accountType = accountType;
        this.cardNumber = cardNumber;
        this.balance = balance;
        this.status = status;
    }

    public long getId() { return id; }
    public long getCustomerId() { return customerId; }
    public String getAccountNumber() { return accountNumber; }
    public String getAccountType() { return accountType; }
    public String getCardNumber() { return cardNumber; }
    public BigDecimal getBalance() { return balance; }
    public String getStatus() { return status; }
}
