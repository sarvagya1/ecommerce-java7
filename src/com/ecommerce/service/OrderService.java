package com.ecommerce.service;

import com.ecommerce.model.*;
import com.ecommerce.repository.OrderRepository;
import com.ecommerce.util.IdGenerator;
import java.util.ArrayList;
import java.util.List;

public class OrderService {
    private OrderRepository orderRepository = new OrderRepository();

    public Order placeOrder(int userId, List<CartItem> cartItems) {
        List<OrderItem> orderItems = new ArrayList<OrderItem>();
        double total = 0;

        for (CartItem cartItem : cartItems) {
            OrderItem item = new OrderItem(
                cartItem.getProduct().getName(),
                cartItem.getQuantity(),
                cartItem.getProduct().getPrice()
            );
            orderItems.add(item);
            total += item.getTotal();
        }

        Order order = new Order(
            IdGenerator.generateId(),
            userId,
            orderItems,
            total
        );

        orderRepository.save(order);
        return order;
    }
}
