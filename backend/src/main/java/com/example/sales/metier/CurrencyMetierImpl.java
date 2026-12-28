package com.example.sales.metier;

import com.example.sales.entities.Currency;
import com.example.sales.repository.CurrencyRepository;

import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class CurrencyMetierImpl implements CurrencyMetier {

    private static final Pattern CODE = Pattern.compile("[A-Z]{3}");

    private final CurrencyRepository repository;

    public CurrencyMetierImpl(CurrencyRepository repository) {
        this.repository = repository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Currency> findAll() {
        return repository.findAll(Sort.by("code"));
    }

    @Override
    @Transactional(readOnly = true)
    public Currency findById(Long id) {
        return repository.findById(id).orElseThrow(() -> new CurrencyException(
                404, "CURRENCY_NOT_FOUND", "Currency " + id + " does not exist."));
    }

    @Override
    public Currency create(Currency input) {
        String code = validate(input);
        if (repository.existsByCode(code)) {
            throw duplicate(code);
        }
        Currency currency = new Currency();
        currency.setCode(code);
        currency.setMinorUnits(input.getMinorUnits());
        return save(currency);
    }

    @Override
    public Currency update(Long id, Currency input) {
        Currency currency = findById(id);
        String code = validate(input);
        if (repository.existsByCodeAndIdNot(code, id)) {
            throw duplicate(code);
        }
        currency.setCode(code);
        currency.setMinorUnits(input.getMinorUnits());
        return save(currency);
    }

    @Override
    public void delete(Long id) {
        Currency currency = findById(id);
        try {
            repository.delete(currency);
            repository.flush(); // surface foreign-key violations here
        } catch (DataIntegrityViolationException e) {
            throw new CurrencyException(409, "CURRENCY_IN_USE",
                    currency.getCode() + " is used by a product or invoice and cannot be deleted.");
        }
    }

    private Currency save(Currency currency) {
        try {
            return repository.saveAndFlush(currency);
        } catch (DataIntegrityViolationException e) {
            throw duplicate(currency.getCode()); // concurrent insert of the same code
        }
    }

    private static String validate(Currency input) {
        if (input == null) {
            throw new CurrencyException(400, "INVALID_CURRENCY", "A currency is required.");
        }
        String code = input.getCode() == null ? "" : input.getCode().trim().toUpperCase(Locale.ROOT);
        if (!CODE.matcher(code).matches()) {
            throw new CurrencyException(400, "INVALID_CODE", "Code must be exactly 3 letters, such as TND.");
        }
        if (input.getMinorUnits() < 0 || input.getMinorUnits() > 4) {
            throw new CurrencyException(400, "INVALID_MINOR_UNITS", "Decimal places must be a whole number from 0 to 4.");
        }
        return code;
    }

    private static CurrencyException duplicate(String code) {
        return new CurrencyException(409, "DUPLICATE_CODE", code + " already exists.");
    }
}
