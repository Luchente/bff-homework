// model/Order.java
package ru.netology.orders.model;
import java.math.BigDecimal;
import java.util.List;
public record Order(Long id, Long userId, BigDecimal amount, String currency, List<OrderItem> items) {}
