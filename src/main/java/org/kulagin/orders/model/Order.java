package org.kulagin.orders.model;

import java.time.LocalDateTime;

public class Order {
    private final String companyName;
    private final LocalDateTime dateTime;
    private final int quantity;

    public Order(String companyName, LocalDateTime dateTime, int quantity) {
        if (companyName == null || companyName.isBlank()) {
            throw new IllegalArgumentException("Название компании не должно быть пустым");
        }
        if (dateTime == null) {
            throw new IllegalArgumentException("Время заказа не должно быть null");
        }
        if (quantity < 0) {
            throw new IllegalArgumentException("Количество цемента не может быть отрицательным");
        }

        this.companyName = companyName.trim();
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
