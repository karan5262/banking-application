package com.bank.bankingapp.controller;

import com.bank.bankingapp.entity.SavingsAccount;
import com.bank.bankingapp.service.SavingsAccountService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/accounts")
public class SavingsAccountController {

    private final SavingsAccountService service;

    public SavingsAccountController(SavingsAccountService service) {
        this.service = service;
    }

    @PostMapping("/create")
    public SavingsAccount createAccount(@RequestBody SavingsAccount account) {
        return service.createAccount(account);
    }
}
