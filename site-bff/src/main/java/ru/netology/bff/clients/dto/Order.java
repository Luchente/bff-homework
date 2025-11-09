// clients/dto/Order.java
package ru.netology.bff.clients.dto;
import java.math.BigDecimal; import java.util.List;
public record Order(Long id, Long userId, BigDecimal amount, String currency, List<OrderItem> items) {}
