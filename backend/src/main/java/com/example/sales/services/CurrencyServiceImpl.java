package com.example.sales.services;

import com.example.sales.entities.Currency;
import com.example.sales.metier.CurrencyMetier;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.net.URI;
import java.util.List;
import org.springframework.stereotype.Component;

@Component
@Path("/api/currencies")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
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
    public Response create(Currency currency) {
        Currency created = metier.create(currency);
        return Response.created(URI.create("/api/currencies/" + created.getId()))
                .entity(created)
                .build();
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
