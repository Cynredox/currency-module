package com.example.sales.services;
import com.example.sales.metier.CurrencyException;
import java.util.Map;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * Applies to the currency controller only, so it cannot change other activities' error replies.
 */
@RestControllerAdvice(assignableTypes = CurrencyServiceImpl.class)
@Order(Ordered.HIGHEST_PRECEDENCE) // ahead of any catch-all handler in the host application
public class CurrencyExceptionMapper {

    @ExceptionHandler(CurrencyException.class)
    public ResponseEntity<Map<String, String>> toResponse(CurrencyException e) {
        return ResponseEntity.status(e.getStatus())
                .contentType(MediaType.APPLICATION_JSON)
                .body(Map.of("code", e.getCode(), "message", e.getMessage()));
    }
}
