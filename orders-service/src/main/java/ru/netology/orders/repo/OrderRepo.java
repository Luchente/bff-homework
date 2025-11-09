// repo/OrderRepo.java
package ru.netology.orders.repo;
import ru.netology.orders.model.*;
import org.springframework.stereotype.Repository;
import java.math.BigDecimal;
import java.util.*;
@Repository
public class OrderRepo {
    private final Map<Long, List<Order>> data = Map.of(
            1L, List.of(
                    new Order(101L, 1L, new BigDecimal("1499.90"), "RUB",
                            List.of(new OrderItem("KB-001","Клавиатура",1,new BigDecimal("1499.90")))),
                    new Order(102L, 1L, new BigDecimal("2499.00"), "RUB",
                            List.of(new OrderItem("MS-010","Мышь",1,new BigDecimal("2499.00"))))
            ),
            2L, List.of()
    );
    public List<Order> findByUser(Long userId){ return data.getOrDefault(userId, List.of()); }
}
