package com.example.cart.service;

import com.example.cart.model.Item;

import java.util.List;

public class CartCalculator {
    public double calculateItemTotal(double price, int quantity) {
        if (price < 0) {
            throw new IllegalArgumentException("Price cannot be negative.");
        }
        if (quantity < 0) {
            throw new IllegalArgumentException("Quantity cannot be negative.");
        }

        return price * quantity;
    }
    public double calculateCartTotal(List<Item> items) {
        double total = 0.0;

        for (Item item : items) {
            total += calculateItemTotal(item.getPrice(), item.getQuantity());
        }

        return total;
    }
}