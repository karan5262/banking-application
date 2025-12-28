package com.bank.bankingapp.service;

import com.bank.bankingapp.entity.SavingsAccount;
import com.bank.bankingapp.entity.Transaction;
import com.bank.bankingapp.repository.SavingsAccountRepository;
import com.bank.bankingapp.repository.TransactionRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class TransactionServiceImpl implements TransactionService {

    private final TransactionRepository transactionRepository;
    private final SavingsAccountRepository accountRepository;

    public TransactionServiceImpl(TransactionRepository transactionRepository,
                                  SavingsAccountRepository accountRepository) {
        this.transactionRepository = transactionRepository;
        this.accountRepository = accountRepository;
    }

    @Override
    public Transaction transfer(Long fromAccountId, Long toAccountId, Double amount) {

        Transaction tx = new Transaction();
        tx.setFromAccountId(fromAccountId);
        tx.setToAccountId(toAccountId);
        tx.setAmount(amount);
        tx.setType("TRANSFER");

        SavingsAccount from = accountRepository.findById(fromAccountId).orElseThrow();
        SavingsAccount to = accountRepository.findById(toAccountId).orElseThrow();

        if (from.getBalance() < amount) {
            tx.setStatus("FAILED");
            tx.setFailureReason("Insufficient balance");
            return transactionRepository.save(tx);
        }

        from.setBalance(from.getBalance() - amount);
        to.setBalance(to.getBalance() + amount);

        accountRepository.save(from);
        accountRepository.save(to);

        tx.setStatus("SUCCESS");
        return transactionRepository.save(tx);
    }

    @Override
    public List<Transaction> getTransactionHistory(Long accountId) {
        return transactionRepository
                .findByFromAccountIdOrToAccountId(accountId, accountId);
    }

    @Override
    public List<Transaction> getFailedTransactions() {
        return transactionRepository.findByStatus("FAILED");
    }

}
