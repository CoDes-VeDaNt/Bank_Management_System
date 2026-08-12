package com.securebank.model;

import java.math.BigDecimal;

public class BankTransaction {
    private long id;
    private String referenceNo;
    private String type;
    private BigDecimal amount;
    private BigDecimal balanceAfter;
    private String description;
    private String createdAt;

    public BankTransaction(long id, String referenceNo, String type, BigDecimal amount,
                           BigDecimal balanceAfter, String description, String createdAt) {
        this.id = id;
        this.referenceNo = referenceNo;
        this.type = type;
        this.amount = amount;
        this.balanceAfter = balanceAfter;
        this.description = description;
        this.createdAt = createdAt;
    }

    public long getId() { return id; }
    public String getReferenceNo() { return referenceNo; }
    public String getType() { return type; }
    public BigDecimal getAmount() { return amount; }
    public BigDecimal getBalanceAfter() { return balanceAfter; }
    public String getDescription() { return description; }
    public String getCreatedAt() { return createdAt; }
}
