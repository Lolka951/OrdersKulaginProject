package org.kulagin.orders.service;

import org.kulagin.orders.config.PricingConfig;
import org.kulagin.orders.model.Order;
import org.kulagin.orders.model.PricedOrder;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

public class OrderProcessingService {
    private final OrderPricingService pricingService;
    private final Discount discount;
    private final OrderTotalsAggregator totalsAggregator;

    public OrderProcessingService(PricingConfig pricingConfig) {
        this.pricingService = new OrderPricingService(pricingConfig.costPerKg());
        this.discount = new Discount(
                pricingConfig.startDiscount(),
                pricingConfig.discountStep()
        );
        this.totalsAggregator = new OrderTotalsAggregator();
    }

    public Map<String, BigDecimal> process(List<Order> orders) {
        List<PricedOrder> basePrices = pricingService.priceOrders(orders);
        List<PricedOrder> discountedPrices = discount.apply(basePrices);
        return totalsAggregator.sumByCompany(discountedPrices);
    }
}
