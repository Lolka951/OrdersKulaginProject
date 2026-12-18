package OrdersKulaginProject.org;

import java.time.LocalDateTime;

public class Order {
    private final String companyName;
    private final LocalDateTime dateTime;
    private final int quantity;

    public Order(String companyName, LocalDateTime dateTime, int quantity) {
        this.companyName = companyName;
        this.dateTime = dateTime;
        this.quantity = quantity;
    }

    public String getCompanyName() {
        return companyName;
    }

    public LocalDateTime getDateTime() {
        return dateTime;
    }

    public int getQuantity() {
        return quantity;
    }

    @Override
    public String toString() {
        return "Имя компании: " + companyName
                + ", дата заказа: " + dateTime
                + ", кол-во кг: " + quantity;
    }
}
