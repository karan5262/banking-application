package com.bank.bankingapp.service;

import com.bank.bankingapp.entity.RecurringDeposit;
import com.bank.bankingapp.repository.RecurringDepositRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RecurringDepositServiceImpl implements RecurringDepositService {

    private final RecurringDepositRepository rdRepository;

    public RecurringDepositServiceImpl(RecurringDepositRepository rdRepository) {
        this.rdRepository = rdRepository;
    }

    @Override
    public RecurringDeposit createRD(Long accountId,
                                     Double monthlyAmount,
                                     Integer durationMonths) {

        double interestRate = 6.5; // fixed RD interest
        double maturityAmount =
                (monthlyAmount * durationMonths)
                        + ((monthlyAmount * durationMonths) * interestRate / 100);

        RecurringDeposit rd = new RecurringDeposit();
        rd.setAccountId(accountId);
        rd.setMonthlyAmount(monthlyAmount);
        rd.setDurationMonths(durationMonths);
        rd.setInterestRate(interestRate);
        rd.setMaturityAmount(maturityAmount);

        return rdRepository.save(rd);
    }

    @Override
    public List<RecurringDeposit> getRDsByAccount(Long accountId) {
        return rdRepository.findByAccountId(accountId);
    }
}
