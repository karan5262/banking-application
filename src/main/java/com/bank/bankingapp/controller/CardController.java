package com.bank.bankingapp.controller;

import com.bank.bankingapp.entity.Card;
import com.bank.bankingapp.service.CardService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/cards")
public class CardController {

    private final CardService cardService;

    public CardController(CardService cardService) {
        this.cardService = cardService;
    }

    @PostMapping("/create/{accountId}")
    public Card createCard(@PathVariable Long accountId) {
        return cardService.createCard(accountId);
    }

    @PutMapping("/enable-international/{accountId}")
    public Card enableInternational(@PathVariable Long accountId) {
        return cardService.enableInternational(accountId);
    }

    @PutMapping("/disable-international/{accountId}")
    public Card disableInternational(@PathVariable Long accountId) {
        return cardService.disableInternational(accountId);
    }

    @GetMapping("/{accountId}")
    public Card getCard(@PathVariable Long accountId) {
        return cardService.getCardByAccountId(accountId);
    }
}
