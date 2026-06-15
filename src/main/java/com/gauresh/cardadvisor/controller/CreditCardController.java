package com.gauresh.cardadvisor.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.gauresh.cardadvisor.entity.CreditCard;
import com.gauresh.cardadvisor.service.CreditCardService;

@RestController
public class CreditCardController {

    private final CreditCardService creditCardService;

    public CreditCardController(
            CreditCardService creditCardService) {
        this.creditCardService = creditCardService;
    }

    @GetMapping("/cards")
    public List<CreditCard> getAllCards() {
        return creditCardService.getAllCards();
    }

    @PostMapping("/cards")
    public CreditCard createCard(
            @RequestBody CreditCard card) {

        return creditCardService.saveCard(card);
    }
}