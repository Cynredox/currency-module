package com.example.sales.entities;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Currency {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 3)
    private String code;

    @Column(nullable = false)
    private int minorUnits = -1; // stays invalid until a value is supplied

    public Currency() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long value) {
        this.id = value;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String value) {
        this.code = value;
    }

    public int getMinorUnits() {
        return minorUnits;
    }

    public void setMinorUnits(int value) {
        this.minorUnits = value;
    }

    /**
     * JSON input: null or a fraction becomes invalid instead of being read as 0 or cut to a whole number.
     */
    @JsonProperty("minorUnits")
    private void readMinorUnits(Number value) {
        boolean whole = value != null && value.doubleValue() == value.intValue();
        this.minorUnits = whole ? value.intValue() : -1;
    }
}
