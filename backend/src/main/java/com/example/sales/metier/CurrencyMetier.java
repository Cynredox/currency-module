package com.example.sales.metier;

import com.example.sales.entities.Currency;

import java.util.List;

public interface CurrencyMetier {

    List<Currency> findAll();

    Currency findById(Long id);

    Currency create(Currency currency);

    Currency update(Long id, Currency currency);

    void delete(Long id);
}
