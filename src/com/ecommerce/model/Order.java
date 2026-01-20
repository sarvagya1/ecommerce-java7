package com.ecommerce.model;

import java.util.List;

public class Order {
    private int orderId;
    private int userId;
    private List<OrderItem> items;
    private double totalAmount;

    public Order(int orderId, int userId, List<OrderItem> items, double totalAmount) {
        this.orderId = orderId;
        this.userId = userId;
        this.items = items;
        this.totalAmount = totalAmount;
    }

    public int getOrderId() { return orderId; }
    public double getTotalAmount() { return totalAmount; }
}
