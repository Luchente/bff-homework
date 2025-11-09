// web/OrderController.java
package ru.netology.orders.web;
import ru.netology.orders.model.Order;
import ru.netology.orders.repo.OrderRepo;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/api/orders")
public class OrderController {
    private final OrderRepo repo;

    public OrderController(OrderRepo repo) {
        this.repo = repo;
    }

    @GetMapping("/by-user/{userId}")
    public List<Order> byUser(@PathVariable("userId") Long userId) {
        return repo.findByUser(userId);
    }
}
