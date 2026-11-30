package com.liverpool.orders.orders.domain.model;

import com.fasterxml.jackson.annotation.JsonCreator;

import java.util.Locale;

public enum SalesChannel {
    ONLINE,
    PHYSICAL,
    UNKNOWN;

    @JsonCreator
    public static SalesChannel fromValue(String value) {
        if (value == null || value.isBlank()) {
            return UNKNOWN;
        }
        try {
            return valueOf(value.trim().toUpperCase(Locale.ROOT));
        } catch (IllegalArgumentException e) {
            return UNKNOWN;
        }
    }
}
