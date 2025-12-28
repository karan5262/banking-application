package com.bank.bankingapp.service;

import com.bank.bankingapp.entity.Beneficiary;

import java.util.List;

public interface BeneficiaryService {

    Beneficiary addBeneficiary(Beneficiary beneficiary);

    List<Beneficiary> getBeneficiariesByAccountId(Long accountId);

    Beneficiary disableBeneficiary(Long beneficiaryId);
}
