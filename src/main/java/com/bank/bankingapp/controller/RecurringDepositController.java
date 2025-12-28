package com.bank.bankingapp.controller;

import com.bank.bankingapp.entity.RecurringDeposit;
import com.bank.bankingapp.service.RecurringDepositService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/rd")
public class RecurringDepositController {

    private final RecurringDepositService rdService;

    public RecurringDepositController(RecurringDepositService rdService) {
        this.rdService = rdService;
    }

    // Create RD
    @PostMapping("/create")
    public RecurringDeposit createRD(@RequestParam Long accountId,
                                     @RequestParam Double monthlyAmount,
                                     @RequestParam Integer durationMonths) {

        return rdService.createRD(accountId, monthlyAmount, durationMonths);
    }

    // View RD by account
    @GetMapping("/{accountId}")
    public List<RecurringDeposit> getRDs(@PathVariable Long accountId) {
        return rdService.getRDsByAccount(accountId);
    }
}
