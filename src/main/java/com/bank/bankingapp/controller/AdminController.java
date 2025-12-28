package com.bank.bankingapp.controller;

import com.bank.bankingapp.entity.Transaction;
import com.bank.bankingapp.service.TransactionService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    private final TransactionService transactionService;

    public AdminController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    @GetMapping("/transactions/failed")
    public List<Transaction> getFailedTransactions() {
        return transactionService.getFailedTransactions();
    }
}
