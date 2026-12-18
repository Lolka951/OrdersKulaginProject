package OrdersKulaginProject.org;

import java.math.BigDecimal;

public record PricedOrder(Order order, BigDecimal totalAmount) {
}
