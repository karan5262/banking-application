package com.bank.bankingapp.service;

import com.bank.bankingapp.entity.Transaction;

import java.util.List;

public interface TransactionService {

    // already existing
    Transaction transfer(Long fromAccountId, Long toAccountId, Double amount);

    // NEW: user transaction history
    List<Transaction> getTransactionHistory(Long accountId);

    // NEW: admin failed transactions
    List<Transaction> getFailedTransactions();
}
