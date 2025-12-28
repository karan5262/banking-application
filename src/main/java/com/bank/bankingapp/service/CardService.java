package com.bank.bankingapp.service;

import com.bank.bankingapp.entity.Card;

public interface CardService {

    Card createCard(Long accountId);

    Card enableInternational(Long accountId);

    Card disableInternational(Long accountId);

    Card getCardByAccountId(Long accountId);
}
