package com.liverpool.orders.orders.application.port.service;

import com.liverpool.orders.orders.application.port.in.ItemSearchResult;
import com.liverpool.orders.orders.application.port.in.OrderSearchCriteria;
import com.liverpool.orders.orders.application.port.in.OrdersQueryUseCase;
import com.liverpool.orders.orders.application.port.in.SearchOrdersUseCase;
import com.liverpool.orders.orders.domain.model.Item;
import com.liverpool.orders.orders.domain.model.Order;

import com.liverpool.orders.orders.domain.search.FuzzyMatcher;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.OptionalInt;
/**
 * Tolerant (type-ahead) search over orders and products, using {@link FuzzyMatcher}.
 *
 * <p><b>Orders:</b> every filter provided must match (AND). An order's score is the sum of the
 * scores of its filters, and results are sorted by score (lower is better), then by {@code
 * orderRef}.
 *
 * <p><b>Products:</b> each item's {@code displayName} is scored on its own; results are sorted by
 * score, then by {@code displayName}.
 */
@Service
public class OrderSearchService implements SearchOrdersUseCase {
  public static final int DEFAULT_LIMIT = 20;

  /** max limit */
  public static final int MAX_LIMIT = 100;

  private final OrdersQueryUseCase ordersQuery;
  private final FuzzyMatcher matcher;

  public OrderSearchService(OrdersQueryUseCase ordersQuery, FuzzyMatcher matcher) {
    this.ordersQuery = ordersQuery;
    this.matcher = matcher;
  }

  @Override
  public List<Order> searchOrders(OrderSearchCriteria criteria) {
    Objects.requireNonNull(criteria, "criteria");
    List<ScoredOrder> results = new ArrayList<>();
    for (Order order : ordersQuery.findAll()) {
      OptionalInt score = scoreOrder(order, criteria);
      if (score.isPresent()) {
        results.add(new ScoredOrder(order, score.getAsInt()));
      }
    }
    return results.stream()
        .sorted(
            Comparator.comparingInt(ScoredOrder::score)
                .thenComparing(scored -> scored.order().orderRef()))
        .limit(sanitizeLimit(criteria.limit()))
        .map(ScoredOrder::order)
        .toList();
  }

  @Override
  public List<ItemSearchResult> searchItems(String query, int limit) {
    if (query == null || query.isBlank()) {
      return List.of();
    }
    List<ItemSearchResult> results = new ArrayList<>();
    for (Order order : ordersQuery.findAll()) {
      for (Item item : order.items()) {
        matcher
            .score(query, item.displayName())
            .ifPresent(score ->
                results.add(new ItemSearchResult(order.orderRef(), order.userId(), item, score)));
      }
    }
    return results.stream()
        .sorted(
            Comparator.comparingInt(ItemSearchResult::score)
                .thenComparing(result -> result.item().displayName()))
        .limit(sanitizeLimit(limit))
        .toList();
  }

  private OptionalInt scoreOrder(Order order, OrderSearchCriteria criteria) {
    String status = order.statusOrder() == null ? null : order.statusOrder().toString();
    List<OptionalInt> scores =
        List.of(
            scoreField(criteria.orderRef(), order.orderRef()),
            scoreField(criteria.orderStatus(), status),
            scoreField(criteria.storeName(), order.storeName()),
            scoreItems(criteria.itemName(), order.items()));
    int total = 0;
    for (OptionalInt score : scores) {
      if (score.isEmpty()) {
        return OptionalInt.empty();
      }
      total += score.getAsInt();
    }
    return OptionalInt.of(total);
  }

  private OptionalInt scoreField(String query, String value) {
    return isBlank(query) ? OptionalInt.of(0) : matcher.score(query, value);
  }

  private OptionalInt scoreItems(String query, List<Item> items) {
    if (isBlank(query)) {
      return OptionalInt.of(0);
    }
    return items.stream()
        .map(item -> matcher.score(query, item.displayName()))
        .filter(OptionalInt::isPresent)
        .mapToInt(OptionalInt::getAsInt)
        .min();
  }

  private static boolean isBlank(String value) {
    return value == null || value.isBlank();
  }

  private static int sanitizeLimit(int limit) {
    if (limit <= 0) {
      return DEFAULT_LIMIT;
    }
    return Math.min(limit, MAX_LIMIT);
  }

  private record ScoredOrder(Order order, int score) {}
}
