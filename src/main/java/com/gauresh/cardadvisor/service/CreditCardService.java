package com.gauresh.cardadvisor.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.gauresh.cardadvisor.entity.CreditCard;
import com.gauresh.cardadvisor.repository.CreditCardRepository;

@Service
public class CreditCardService {

    private final CreditCardRepository creditCardRepository;

    public CreditCardService(CreditCardRepository creditCardRepository) {
        this.creditCardRepository = creditCardRepository;
    }

    public List<CreditCard> getAllCards() {
        return creditCardRepository.findAll();
    }

    public CreditCard saveCard(CreditCard card) {
        return creditCardRepository.save(card);
    }

}

