package com.bank.bankingapp.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "recurring_deposit")
public class RecurringDeposit {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long rdId;

    private Long accountId;

    private Double monthlyAmount;

    private Integer durationMonths;

    private Double interestRate;

    private Double maturityAmount;

    private LocalDate startDate;

    private String status; // ACTIVE, COMPLETED

    public RecurringDeposit() {
        this.startDate = LocalDate.now();
        this.status = "ACTIVE";
    }

    public Long getRdId() {
        return rdId;
    }

    public Long getAccountId() {
        return accountId;
    }

    public void setAccountId(Long accountId) {
        this.accountId = accountId;
    }

    public Double getMonthlyAmount() {
        return monthlyAmount;
    }

    public void setMonthlyAmount(Double monthlyAmount) {
        this.monthlyAmount = monthlyAmount;
    }

    public Integer getDurationMonths() {
        return durationMonths;
    }

    public void setDurationMonths(Integer durationMonths) {
        this.durationMonths = durationMonths;
    }

    public Double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(Double interestRate) {
        this.interestRate = interestRate;
    }

    public Double getMaturityAmount() {
        return maturityAmount;
    }

    public void setMaturityAmount(Double maturityAmount) {
        this.maturityAmount = maturityAmount;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
