package com.ecommerce.util;

public class IdGenerator {
    private static int counter = 1;

    public static int generateId() {
        return counter++;
    }
}
