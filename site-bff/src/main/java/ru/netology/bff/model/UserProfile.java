// model/UserProfile.java
package ru.netology.bff.model;
import ru.netology.bff.clients.dto.*; import java.math.BigDecimal; import java.util.List;
public record UserProfile(User user, List<Order> orders, Stats stats) {
    public record Stats(int ordersCount, BigDecimal totalSpent, String currency) {}
}
