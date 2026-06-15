package com.gauresh.cardadvisor.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.gauresh.cardadvisor.entity.CreditCard;

public interface CreditCardRepository
        extends JpaRepository<CreditCard, Long> {

    List<CreditCard> findByIssuer(String issuer);
}