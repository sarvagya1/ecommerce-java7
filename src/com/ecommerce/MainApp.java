package com.ecommerce;

import com.ecommerce.model.Product;
import com.ecommerce.model.User;
import com.ecommerce.service.*;

public class MainApp {
    public static void main(String[] args) {
        var userService = new UserService();
        var productService = new ProductService();
        var cartService = new CartService();
        var orderService = new OrderService();

        var user = userService.registerUser("Alice", "alice@test.com");

        var p1 = productService.addProduct("Laptop", 50000);
        var p2 = productService.addProduct("Mouse", 500);

        cartService.addToCart(p1, 1);
        cartService.addToCart(p2, 2);

        System.out.println("Cart Total: " + cartService.calculateTotal());

        orderService.placeOrder(user.getId(), cartService.getCartItems());
        System.out.println("Order placed successfully!");
    }
}
