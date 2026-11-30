package com.liverpool.orders.orders.domain;

import com.liverpool.orders.orders.domain.model.Order;
import com.liverpool.orders.orders.domain.model.OrderSummary;
import com.liverpool.orders.orders.domain.model.SalesChannel;
import com.liverpool.orders.orders.utils.MockUp;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class OrdersTest {
    private final ObjectMapper mapper = new ObjectMapper();

    @Test
    public void ordersTest() throws IOException {
        var orderSummary = MockUp.loadOrders(mapper).getFirst();
        var items = MockUp.itemsById(mapper);

        var order = Order.create(orderSummary, items);
        assertEquals(2, order.items().size());
        assertEquals("Pantalón Levi´s", order.items().get(0).displayName());
        assertEquals(3, order.items().get(0).quantity());
        assertEquals(SalesChannel.ONLINE, order.channel());

    }
}
