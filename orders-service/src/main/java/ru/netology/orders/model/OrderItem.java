// model/OrderItem.java
package ru.netology.orders.model;
import java.math.BigDecimal;
public record OrderItem(String sku, String name, int qty, BigDecimal unitPrice) {}
