package com.bank.bankingapp.repository;

import com.bank.bankingapp.entity.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {

    // Fetch all transactions where account is sender OR receiver
    List<Transaction> findByFromAccountIdOrToAccountId(Long fromAccountId, Long toAccountId);

    // Fetch only FAILED transactions (Admin use)
    List<Transaction> findByStatus(String status);
}
