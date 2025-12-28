package com.bank.bankingapp.service;

import com.bank.bankingapp.entity.Beneficiary;
import com.bank.bankingapp.repository.BeneficiaryRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BeneficiaryServiceImpl implements BeneficiaryService {

    private final BeneficiaryRepository repository;

    public BeneficiaryServiceImpl(BeneficiaryRepository repository) {
        this.repository = repository;
    }

    @Override
    public Beneficiary addBeneficiary(Beneficiary beneficiary) {
        return repository.save(beneficiary);
    }

    @Override
    public List<Beneficiary> getBeneficiariesByAccountId(Long accountId) {
        return repository.findByAccountId(accountId);
    }

    @Override
    public Beneficiary disableBeneficiary(Long beneficiaryId) {
        Beneficiary beneficiary = repository.findById(beneficiaryId).orElseThrow();
        beneficiary.setStatus("INACTIVE");
        return repository.save(beneficiary);
    }
}
