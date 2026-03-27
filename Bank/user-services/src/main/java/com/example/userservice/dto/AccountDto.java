package com.example.userservice.dto;

public class AccountDto {

    private Long id;

    private String accountNumber;

    private String accountType;

    private Double balance;

    private Double minimumBalance;

    public Long getId() {
        return id;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getAccountType() {
        return accountType;
    }

    public Double getBalance() {
        return balance;
    }

    public Double getMinimumBalance() {
        return minimumBalance;
    }

}