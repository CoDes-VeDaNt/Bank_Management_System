package com.securebank.model;

public class Customer {
    private long id;
    private String applicationNo;
    private String fullName;
    private String email;

    public Customer(long id, String applicationNo, String fullName, String email) {
        this.id = id;
        this.applicationNo = applicationNo;
        this.fullName = fullName;
        this.email = email;
    }

    public long getId() { return id; }
    public String getApplicationNo() { return applicationNo; }
    public String getFullName() { return fullName; }
    public String getEmail() { return email; }
}
