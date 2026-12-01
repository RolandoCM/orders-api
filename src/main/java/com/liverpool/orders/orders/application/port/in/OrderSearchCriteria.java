package com.liverpool.orders.orders.application.port.in;
/**
 * Order search filters. Every filter is optional (blank means "not used") and the ones provided are
 * combined with AND.
 *
 * @param orderStatus text matched against the estimated delivery date in ISO format ({@code
 *     yyyy-MM-dd}), so {@code "2025-11"} finds every order due in November 2025
 * @param itemName text matched against the {@code displayName} of any product in the order
 * @param limit maximum results; values of 0 or less use the default, larger values are capped
 */
public record OrderSearchCriteria(
    String orderRef, String orderStatus, String storeName, String itemName, int limit) {}
