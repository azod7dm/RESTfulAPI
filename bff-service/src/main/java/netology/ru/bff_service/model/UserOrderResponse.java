package netology.ru.bff_service.model;

import netology.ru.user_service.model.User;
import netology.ru.order_service.model.Order;

public class UserOrderResponse {
    private User user;
    private Order order;

    // Геттеры
    public User getUser() {
        return user;
    }

    public Order getOrder() {
        return order;
    }

    // Сеттеры
    public void setUser(User user) {
        this.user = user;
    }

    public void setOrder(Order order) {
        this.order = order;
    }
}

