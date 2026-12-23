package org.kulagin.orders.service;

import org.junit.jupiter.api.Test;
import org.kulagin.orders.config.PricingConfig;
import org.kulagin.orders.model.Order;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;

class OrderProcessingServiceTest {

    @Test
    void sortsOrdersAppliesSequentialDiscountsAndSumsByCompany() {
        Order laterOrderForA = new Order(
                "A", LocalDateTime.of(2026, 2, 9, 11, 0), 3
        );
        Order firstOrderForA = new Order(
                "A", LocalDateTime.of(2026, 2, 9, 9, 0), 1
        );
        Order middleOrderForB = new Order(
                "B", LocalDateTime.of(2026, 2, 9, 10, 0), 2
        );
        List<Order> orders = new ArrayList<>(List.of(
                laterOrderForA,
                middleOrderForB,
                firstOrderForA
        ));
        List<Order> originalOrder = List.copyOf(orders);

        OrderProcessingService service = new OrderProcessingService(
                new PricingConfig(
                        new BigDecimal("100"),
                        new BigDecimal("0.50"),
                        new BigDecimal("0.05")
                )
        );

        Map<String, BigDecimal> totals = service.process(orders);

        assertAmountEquals("230.00", totals.get("A"));
        assertAmountEquals("110.00", totals.get("B"));
        assertEquals(originalOrder, orders);
        assertEquals(totals, service.process(orders));
    }

    @Test
    void usesFullPriceForEveryOrderAfterDiscountReachesZero() {
        List<Order> orders = List.of(
                new Order("C", LocalDateTime.of(2026, 2, 9, 11, 0), 1),
                new Order("A", LocalDateTime.of(2026, 2, 9, 9, 0), 1),
                new Order("B", LocalDateTime.of(2026, 2, 9, 10, 0), 1)
        );

        OrderProcessingService service = new OrderProcessingService(
                new PricingConfig(
                        new BigDecimal("100"),
                        new BigDecimal("0.10"),
                        new BigDecimal("0.10")
                )
        );

        Map<String, BigDecimal> totals = service.process(orders);

        assertAmountEquals("90.00", totals.get("A"));
        assertAmountEquals("100.00", totals.get("B"));
        assertAmountEquals("100.00", totals.get("C"));
    }

    private static void assertAmountEquals(String expected, BigDecimal actual) {
        assertEquals(0, new BigDecimal(expected).compareTo(actual));
    }
}
