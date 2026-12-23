package org.kulagin.orders.service;

import org.kulagin.orders.model.Order;
import org.kulagin.orders.model.PricedOrder;

import java.math.BigDecimal;
import java.util.Comparator;
import java.util.List;

public class OrderPricingService {
    private final BigDecimal costPerKg;

    public OrderPricingService(BigDecimal costPerKg) {
        this.costPerKg = costPerKg;
    }

    public List<PricedOrder> priceOrders(List<Order> orders) {
        return orders.stream()
                .sorted(Comparator.comparing(Order::getDateTime))
                .map(order -> new PricedOrder(
                        order,
                        costPerKg.multiply(BigDecimal.valueOf(order.getQuantity()))
                ))
                .toList();
    }
}
