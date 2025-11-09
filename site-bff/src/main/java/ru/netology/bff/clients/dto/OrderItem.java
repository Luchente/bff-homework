// clients/dto/OrderItem.java
package ru.netology.bff.clients.dto;
import java.math.BigDecimal;
public record OrderItem(String sku, String name, int qty, BigDecimal unitPrice) {}
