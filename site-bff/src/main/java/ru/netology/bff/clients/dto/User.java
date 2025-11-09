// clients/dto/User.java
package ru.netology.bff.clients.dto;
public record User(Long id, String fullName, String shippingAddress, String phone, String email) {}
