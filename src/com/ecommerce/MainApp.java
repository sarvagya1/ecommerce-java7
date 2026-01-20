package com.ecommerce;

import com.ecommerce.model.Product;
import com.ecommerce.model.User;
import com.ecommerce.service.*;

public class MainApp {
    public static void main(String[] args) {
        UserService userService = new UserService();
        ProductService productService = new ProductService();
        CartService cartService = new CartService();
        OrderService orderService = new OrderService();

        User user = userService.registerUser("Alice", "alice@test.com");

        Product p1 = productService.addProduct("Laptop", 50000);
        Product p2 = productService.addProduct("Mouse", 500);

        cartService.addToCart(p1, 1);
        cartService.addToCart(p2, 2);

        System.out.println("Cart Total: " + cartService.calculateTotal());

        orderService.placeOrder(user.getId(), cartService.getCartItems());
        System.out.println("Order placed successfully!");
    }
}
