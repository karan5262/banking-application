package com.bank.bankingapp.controller;

import com.bank.bankingapp.entity.Transaction;
import com.bank.bankingapp.service.TransactionService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {

    private final TransactionService service;

    public TransactionController(TransactionService service) {
        this.service = service;
    }

    // Transfer money
    @PostMapping("/transfer")
    public Transaction transfer(@RequestParam Long fromAccountId,
                                @RequestParam Long toAccountId,
                                @RequestParam Double amount) {
        return service.transfer(fromAccountId, toAccountId, amount);
    }

    // Transaction history (USER)
    @GetMapping("/history/{accountId}")
    public List<Transaction> getTransactionHistory(@PathVariable Long accountId) {
        return service.getTransactionHistory(accountId);
    }
}
