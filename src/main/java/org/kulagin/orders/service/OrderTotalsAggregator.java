package org.kulagin.orders.service;

import org.kulagin.orders.model.PricedOrder;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class OrderTotalsAggregator {
    public Map<String, BigDecimal> sumByCompany(List<PricedOrder> orders) {
        return orders.stream()
                .collect(Collectors.groupingBy(
                        pricedOrder -> pricedOrder.order().getCompanyName(),
                        Collectors.reducing(
                                BigDecimal.ZERO,
                                PricedOrder::totalAmount,
                                BigDecimal::add
                        )
                ));
    }
}
