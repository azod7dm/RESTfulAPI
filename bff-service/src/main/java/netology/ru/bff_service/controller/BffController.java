package netology.ru.bff_service.controller;

import netology.ru.bff_service.model.UserOrderResponse;
import netology.ru.bff_service.client.UserClient;
import netology.ru.bff_service.client.OrderClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class BffController {

    @Autowired
    private UserClient userClient;

    @Autowired
    private OrderClient orderClient;

    @GetMapping("/api/site-bff/user/{userId}")
    public UserOrderResponse getUserOrders(@PathVariable String userId) {
        User user = userClient.getUserById(userId);
        Order order = orderClient.getOrderByUserId(userId);

        UserOrderResponse response = new UserOrderResponse();
        response.setUser(user);
        response.setOrder(order);

        return response;
    }
}
