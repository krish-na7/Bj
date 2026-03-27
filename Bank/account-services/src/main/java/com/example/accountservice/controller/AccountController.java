package com.example.accountservice.controller;

import com.example.accountservice.dto.CreateAccountDto;
import com.example.accountservice.dto.TransactionDto;
import com.example.accountservice.entity.Account;
import com.example.accountservice.service.AccountService;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/accounts")
public class AccountController {

    @Autowired
    private AccountService service;

    @PostMapping("/create")
    public Account createAccount(
            @RequestBody CreateAccountDto dto){

        return service.createAccount(dto);

    }

    @GetMapping("/user/{userId}")
    public List<Account>
    getAccountsByUserId(
            @PathVariable Long userId){

        return service
                .getAccountsByUserId(userId);

    }
    @GetMapping("/{accountNumber}")
    public Account getAccount(

            @PathVariable
            String accountNumber){

        return service
                .getAccountByNumber(
                        accountNumber);

    }

    @PostMapping("/deposit")
    public Account deposit(
            @RequestBody TransactionDto dto){

        return service.deposit(dto);

    }

    @PostMapping("/withdraw")
    public Account withdraw(
            @RequestBody TransactionDto dto){

        return service.withdraw(dto);

    }
}