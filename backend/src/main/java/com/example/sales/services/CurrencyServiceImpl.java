package com.example.sales.services;

import com.example.sales.entities.Currency;
import com.example.sales.metier.CurrencyMetier;

import java.net.URI;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

@RestController
public class CurrencyServiceImpl implements CurrencyService {

    private final CurrencyMetier metier;

    public CurrencyServiceImpl(CurrencyMetier metier) {
        this.metier = metier;
    }

    @Override
    public List<Currency> findAll() {
        return metier.findAll();
    }

    @Override
    public Currency findById(Long id) {
        return metier.findById(id);
    }

    @Override
    public ResponseEntity<Currency> create(Currency currency) {
        Currency created = metier.create(currency);
        URI location = ServletUriComponentsBuilder.fromCurrentContextPath()
                .path("/api/currencies/{id}")
                .buildAndExpand(created.getId())
                .toUri();
        return ResponseEntity.created(location).body(created);
    }

    @Override
    public Currency update(Long id, Currency currency) {
        return metier.update(id, currency);
    }

    @Override
    public void delete(Long id) {
        metier.delete(id);
    }
}
