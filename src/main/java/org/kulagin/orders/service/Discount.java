package org.kulagin.orders.service;

import org.kulagin.orders.model.PricedOrder;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Discount {

    private final BigDecimal startDiscount;
    private final BigDecimal discountStep;

    public Discount(BigDecimal startDiscount, BigDecimal discountStep) {
        if (startDiscount == null
                || startDiscount.compareTo(BigDecimal.ZERO) < 0
                || startDiscount.compareTo(BigDecimal.ONE) > 0) {
            throw new IllegalArgumentException("Стартовая скидка должна быть от 0 до 1");
        }
        if (discountStep == null || discountStep.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Шаг скидки не может быть отрицательным");
        }

        this.startDiscount = startDiscount;
        this.discountStep = discountStep;
    }

    public List<PricedOrder> apply(List<PricedOrder> pricedOrders) {
        List<PricedOrder> discountedOrders = new ArrayList<>(pricedOrders.size());
        BigDecimal currentDiscount = startDiscount;
        for (PricedOrder pricedOrder : pricedOrders) {
            BigDecimal paymentFactor = BigDecimal.ONE.subtract(currentDiscount);
            BigDecimal discountedAmount = paymentFactor.multiply(pricedOrder.totalAmount());
            discountedOrders.add(new PricedOrder(pricedOrder.order(), discountedAmount));
            currentDiscount = currentDiscount.subtract(discountStep).max(BigDecimal.ZERO);
        }
        return List.copyOf(discountedOrders);
    }
}
