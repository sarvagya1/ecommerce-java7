package com.ecommerce.service;

import com.ecommerce.model.*;
import com.ecommerce.repository.OrderRepository;
import com.ecommerce.util.IdGenerator;
import java.util.ArrayList;
import java.util.List;

public class OrderService {
    private OrderRepository orderRepository = new OrderRepository();

    public Order placeOrder(int userId, List<CartItem> cartItems) {
        List<OrderItem> orderItems = new ArrayList<>();
        double total = 0;

        for (CartItem cartItem : cartItems) {
            var item = new OrderItem(
                cartItem.getProduct().getName(),
                cartItem.getQuantity(),
                cartItem.getProduct().getPrice()
            );
            orderItems.add(item);
            total += item.getTotal();
        }

        var order = new Order(
            IdGenerator.generateId(),
            userId,
            orderItems,
            total
        );

        orderRepository.save(order);
        return order;
    }
}
