package com.bank.bankingapp.service;

import com.bank.bankingapp.entity.SavingsAccount;

public interface SavingsAccountService {
    SavingsAccount createAccount(SavingsAccount account);

    void updateBalance(Long accountId, Double newBalance);


}

