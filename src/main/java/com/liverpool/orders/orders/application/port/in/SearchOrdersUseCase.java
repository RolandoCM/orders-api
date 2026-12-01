package com.liverpool.orders.orders.application.port.in;

import com.liverpool.orders.orders.domain.model.Order;
import java.util.List;
/** Input port for the tolerant (type-ahead) search of orders and products. */
public interface SearchOrdersUseCase {

  List<Order> searchOrders(OrderSearchCriteria criteria);

  List<ItemSearchResult> searchItems(String query, int limit);
}
