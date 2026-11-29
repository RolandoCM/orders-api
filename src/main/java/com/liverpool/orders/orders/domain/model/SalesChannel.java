package com.liverpool.orders.orders.domain.model;

import java.util.Locale;

public enum SalesChannel {
    ONLINE,
    PHYSICAL,
    UNKNOWN;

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
