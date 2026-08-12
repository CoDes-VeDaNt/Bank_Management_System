package com.securebank.model;

public class Session {
    private final Customer customer;
    private final Account account;

    public Session(Customer customer, Account account) {
        this.customer = customer;
        this.account = account;
    }

    public Customer getCustomer() { return customer; }
    public Account getAccount() { return account; }

    public String getMaskedCard() {
        String card = account.getCardNumber();
        return card.substring(0, 4) + " **** **** " + card.substring(12);
    }
}
