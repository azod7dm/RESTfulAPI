package netology.ru.order_service.controller;

import netology.ru.order_service.model.Order;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
public class OrderController {

    private static final Map<String, Order> orderDatabase = new HashMap<>();

    static {
        Order order = new Order();
        order.setId("1");
        order.setUserId("1");
        order.setTotalAmount(100.0);
        order.setCurrency("RUB");
        order.setItems(List.of("Item1", "Item2"));
        orderDatabase.put(order.getUserId(), order);
    }

    @GetMapping("/api/orders/by-user/{userId}")
    public Order getOrderByUserId(@PathVariable String userId) {
        return orderDatabase.get(userId);
    }
}