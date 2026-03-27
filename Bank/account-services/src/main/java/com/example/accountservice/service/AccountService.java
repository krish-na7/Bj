package com.example.accountservice.service;

import com.example.accountservice.dto.CreateAccountDto;
import com.example.accountservice.dto.TransactionDto;
import com.example.accountservice.entity.Account;
import com.example.accountservice.repository.AccountRepository;
import com.example.accountservice.util.AccountNumberGenerator;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AccountService {

    @Autowired
    private AccountRepository repository;

    public Account createAccount(
            CreateAccountDto dto){

        Account account =
                new Account();

        account.setUserId(
                dto.getUserId()
        );

        account.setAccountType(
                dto.getAccountType()
        );

        String accountNumber =
                AccountNumberGenerator.generate();

        account.setAccountNumber(
                accountNumber
        );

        if(dto.getAccountType()
                .equalsIgnoreCase("SAVING")){

            account.setMinimumBalance(1000.0);

            account.setBalance(1000.0);

        }
        else{

            account.setMinimumBalance(5000.0);

            account.setBalance(5000.0);

        }

        return repository.save(account);

    }

    public List<Account>
    getAccountsByUserId(
            Long userId){

        return repository
                .findByUserId(userId);

    }

    public Account deposit(
            TransactionDto dto){

        Account account =
                repository
                        .findByAccountNumber(
                                dto.getAccountNumber())
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Account not found"
                                ));

        if(dto.getAmount() <= 0){

            throw new RuntimeException(
                    "Invalid deposit amount"
            );

        }

        account.setBalance(
                account.getBalance()
                        + dto.getAmount()
        );

        return repository.save(account);

    }

    public Account withdraw(
            TransactionDto dto){

        Account account =
                repository
                        .findByAccountNumber(
                                dto.getAccountNumber())
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Account not found"
                                ));

        double newBalance =
                account.getBalance()
                        - dto.getAmount();

        if(dto.getAmount() <= 0){

            throw new RuntimeException(
                    "Invalid withdrawal amount"
            );

        }

        if(newBalance <
                account.getMinimumBalance()){

            throw new RuntimeException(
                    "Minimum balance violation"
            );

        }

        account.setBalance(
                newBalance
        );

        return repository.save(account);

    }
    public Account
    getAccountByNumber(
            String accountNumber){

        return repository
                .findByAccountNumber(accountNumber)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Account not found"
                        ));

    }
}