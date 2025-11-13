package netology.ru.user_service.controller;

import netology.ru.user_service.model.User;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
public class UserController {

    private static final Map<String, User> userDatabase = new HashMap<>();

    static {
        User user = new User();
        user.setId("1");
        user.setFullName("Иван Иванов");
        user.setDeliveryAddress("Москва, ул. Пушкина, д. 1");
        user.setPhoneNumber("+7 999 123 45 67");
        user.setEmail("ivan.ivanov@example.com");
        userDatabase.put(user.getId(), user);
    }

    @GetMapping("/api/users/{userId}")
    public User getUserById(@PathVariable String userId) {
        return userDatabase.get(userId);
    }
}
