package com.example.sales.metier;

/**
 * A business error, carrying the HTTP status the REST layer should answer with.
 */
public class CurrencyException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    private final int status;
    private final String code;

    public CurrencyException(int status, String code, String message) {
        super(message);
        this.status = status;
        this.code = code;
    }

    public int getStatus() {
        return status;
    }

    public String getCode() {
        return code;
    }
}
