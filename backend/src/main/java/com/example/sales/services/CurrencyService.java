package com.example.sales.services;

import com.example.sales.entities.Currency;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.List;

@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public interface CurrencyService {

    @GET
    @Path("/")
    List<Currency> findAll();

    @GET
    @Path("/{id}")
    Currency findById(@PathParam("id") Long id);

    @POST
    @Path("/")
    Response create(Currency currency);

    @PUT
    @Path("/{id}")
    Currency update(@PathParam("id") Long id, Currency currency);

    @DELETE
    @Path("/{id}")
    void delete(@PathParam("id") Long id);
}
