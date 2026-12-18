package OrdersKulaginProject.org;

import java.math.BigDecimal;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class OrdersHandler {

    private final List<Order> orders;
    private final BigDecimal costPerKg;
    private final Discount discount;

    public OrdersHandler(List<Order> orders, PricingConfig pricingConfig) {
        this.orders = List.copyOf(orders);
        this.costPerKg = pricingConfig.costPerKg();
        this.discount = new Discount(
                pricingConfig.startDiscount(),
                pricingConfig.discountStep()
        );
    }
    public List<Order> getOrders() {
        return orders;
    }

    public List<Order> sortOrdersByTime() {
        return orders.stream()
                .sorted(Comparator.comparing(Order::getDateTime))
                .toList();
    }

    public List<PricedOrder> costEachOrder() {
        return sortOrdersByTime().stream()
                .map(order -> new PricedOrder(
                        order,
                        costPerKg.multiply(BigDecimal.valueOf(order.getQuantity()))
                ))
                .toList();
    }

    public Map<String, BigDecimal> sumOrdersByCompany(List<PricedOrder> pricedOrders) {
        return pricedOrders.stream()
                .collect(Collectors.groupingBy(
                        pricedOrder -> pricedOrder.order().getCompanyName(),
                        Collectors.reducing(
                                BigDecimal.ZERO,
                                PricedOrder::totalAmount,
                                BigDecimal::add
                        )
                ));
    }

    public Map<String, BigDecimal> packOrders() {
        return sumOrdersByCompany(discount.apply(costEachOrder()));
    }

    public void printOrders() {
        for (Order order : orders) {
            System.out.println(order.toString());
        }
    }
}
