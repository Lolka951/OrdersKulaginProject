package org.kulagin.orders.model;

import java.math.BigDecimal;

public record PricedOrder(Order order, BigDecimal totalAmount) {
}
