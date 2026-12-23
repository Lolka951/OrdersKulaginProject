package org.kulagin.orders.config;

import java.math.BigDecimal;

public record PricingConfig(
        BigDecimal costPerKg,
        BigDecimal startDiscount,
        BigDecimal discountStep
) {
    public PricingConfig {
        if (costPerKg == null || costPerKg.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Цена за кг не может быть отрицательной или null");
        }
        if (startDiscount == null
                || startDiscount.compareTo(BigDecimal.ZERO) < 0
                || startDiscount.compareTo(BigDecimal.ONE) > 0) {
            throw new IllegalArgumentException("Стартовая скидка должна быть от 0 до 1");
        }
        if (discountStep == null || discountStep.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Шаг скидки не может быть отрицательным");
        }
    }
}
