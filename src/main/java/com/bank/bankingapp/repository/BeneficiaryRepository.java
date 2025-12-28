package com.bank.bankingapp.repository;

import com.bank.bankingapp.entity.Beneficiary;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BeneficiaryRepository extends JpaRepository<Beneficiary, Long> {

    List<Beneficiary> findByAccountId(Long accountId);
}
