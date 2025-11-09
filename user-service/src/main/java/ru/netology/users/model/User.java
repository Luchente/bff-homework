// model/User.java
package ru.netology.users.model;
public record User(Long id, String fullName, String shippingAddress, String phone, String email) {}
