package com.bank.bankingapp.controller;

import com.bank.bankingapp.entity.Beneficiary;
import com.bank.bankingapp.service.BeneficiaryService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/beneficiaries")
public class BeneficiaryController {

    private final BeneficiaryService service;

    public BeneficiaryController(BeneficiaryService service) {
        this.service = service;
    }

    @PostMapping("/add")
    public Beneficiary addBeneficiary(@RequestBody Beneficiary beneficiary) {
        return service.addBeneficiary(beneficiary);
    }

    @GetMapping("/account/{accountId}")
    public List<Beneficiary> getBeneficiaries(@PathVariable Long accountId) {
        return service.getBeneficiariesByAccountId(accountId);
    }

    @PutMapping("/{beneficiaryId}/disable")
    public Beneficiary disableBeneficiary(@PathVariable Long beneficiaryId) {
        return service.disableBeneficiary(beneficiaryId);
    }
}
