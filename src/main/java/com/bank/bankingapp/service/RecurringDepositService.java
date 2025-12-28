package com.bank.bankingapp.service;

import com.bank.bankingapp.entity.RecurringDeposit;

import java.util.List;

public interface RecurringDepositService {

    RecurringDeposit createRD(Long accountId,
                              Double monthlyAmount,
                              Integer durationMonths);

    List<RecurringDeposit> getRDsByAccount(Long accountId);
}
