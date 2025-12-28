package com.bank.bankingapp.service;

import com.bank.bankingapp.entity.SavingsAccount;
import com.bank.bankingapp.repository.SavingsAccountRepository;
import org.springframework.stereotype.Service;

@Service
public class SavingsAccountServiceImpl implements SavingsAccountService {

    private final SavingsAccountRepository repository;

    public SavingsAccountServiceImpl(SavingsAccountRepository repository) {
        this.repository = repository;
    }

    @Override
    public SavingsAccount createAccount(SavingsAccount account) {
        return repository.save(account);
    }

    @Override
    public void updateBalance(Long accountId, Double newBalance) {
        SavingsAccount account = repository.findById(accountId).orElseThrow();
        account.setBalance(newBalance);
        repository.save(account);
    }

}
