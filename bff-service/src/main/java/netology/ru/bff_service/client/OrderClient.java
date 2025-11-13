package netology.ru.bff_service.client;

import netology.ru.bff_service.model.Order;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "order-service", url = "http://localhost:8082")
public interface OrderClient {

    @GetMapping("/api/orders/by-user/{userId}")
    Order getOrderByUserId(@PathVariable("userId") String userId);
}
