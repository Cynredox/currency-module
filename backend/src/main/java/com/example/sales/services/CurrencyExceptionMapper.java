package com.example.sales.services;

import com.example.sales.metier.CurrencyException;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import java.util.Map;

/** Handles only CurrencyException, so it cannot change other activities' error replies. */
public class CurrencyExceptionMapper implements ExceptionMapper<CurrencyException> {

    @Override
    public Response toResponse(CurrencyException e) {
        return Response.status(e.getStatus())
                .type(MediaType.APPLICATION_JSON)
                .entity(Map.of("code", e.getCode(), "message", e.getMessage()))
                .build();
    }
}
