package com.example.accountservice.entity;

import jakarta.persistence.*;

@Entity
@Table(name="accounts")
public class Account {

    @Id
    @GeneratedValue(strategy=
            GenerationType.IDENTITY)
    private Long id;

    @Column(unique=true)
    private String accountNumber;

    private String accountType;

    private Double balance;

    private Double minimumBalance;

    private Long userId;

    public Long getId() {
        return id;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(
            String accountNumber) {

        this.accountNumber =
                accountNumber;

    }

    public String getAccountType() {
        return accountType;
    }

    public void setAccountType(
            String accountType) {

        this.accountType =
                accountType;

    }

    public Double getBalance() {
        return balance;
    }

    public void setBalance(Double balance) {
        this.balance = balance;
    }

    public Double getMinimumBalance() {
        return minimumBalance;
    }

    public void setMinimumBalance(
            Double minimumBalance) {

        this.minimumBalance =
                minimumBalance;

    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }
}