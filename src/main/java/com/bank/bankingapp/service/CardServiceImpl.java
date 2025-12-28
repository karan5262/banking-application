package com.bank.bankingapp.service;

import com.bank.bankingapp.entity.Card;
import com.bank.bankingapp.repository.CardRepository;
import org.springframework.stereotype.Service;

@Service
public class CardServiceImpl implements CardService {

    private final CardRepository cardRepository;

    public CardServiceImpl(CardRepository cardRepository) {
        this.cardRepository = cardRepository;
    }

    @Override
    public Card createCard(Long accountId) {

        Card card = new Card();
        card.setAccountId(accountId);

        return cardRepository.save(card);
    }

    @Override
    public Card enableInternational(Long accountId) {

        Card card = cardRepository.findByAccountId(accountId)
                .orElseThrow(() -> new RuntimeException("Card not found"));

        card.setInternationalEnabled(true);
        return cardRepository.save(card);
    }

    @Override
    public Card disableInternational(Long accountId) {

        Card card = cardRepository.findByAccountId(accountId)
                .orElseThrow(() -> new RuntimeException("Card not found"));

        card.setInternationalEnabled(false);
        return cardRepository.save(card);
    }

    @Override
    public Card getCardByAccountId(Long accountId) {
        return cardRepository.findByAccountId(accountId)
                .orElseThrow(() -> new RuntimeException("Card not found"));
    }
}
