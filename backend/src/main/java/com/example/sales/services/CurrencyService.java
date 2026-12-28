package com.example.sales.services;

import com.example.sales.entities.Currency;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;

@RequestMapping(path = "/api/currencies", produces = MediaType.APPLICATION_JSON_VALUE)
public interface CurrencyService {

    @GetMapping
    List<Currency> findAll();

    @GetMapping("/{id}")
    Currency findById(@PathVariable("id") Long id);

    // required = false: an empty body reaches the business rules and gets INVALID_CURRENCY.
    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    ResponseEntity<Currency> create(@RequestBody(required = false) Currency currency);

    @PutMapping(path = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE)
    Currency update(@PathVariable("id") Long id, @RequestBody(required = false) Currency currency);

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    void delete(@PathVariable("id") Long id);
}
