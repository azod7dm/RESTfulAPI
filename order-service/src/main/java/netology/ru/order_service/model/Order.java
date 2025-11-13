package netology.ru.order_service.model;

import java.util.List;

public class Order {
    private String id;
    private String userId;
    private double totalAmount;
    private String currency;
    private List<String> items;

    // Геттеры
    public String getId() {
        return id;
    }

    public String getUserId() {
        return userId;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public String getCurrency() {
        return currency;
    }

    public List<String> getItems() {
        return items;
    }

    // Сеттеры
    public void setId(String id) {
        this.id = id;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public void setItems(List<String> items) {
        this.items = items;
    }
}
