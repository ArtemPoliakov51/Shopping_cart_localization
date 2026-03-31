package com.example.cart.service;

import com.example.cart.model.Item;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class CartCalculatorTest {

    private final CartCalculator calculator = new CartCalculator();

    @Test
    void testCalculateItemTotal() {
        double result = calculator.calculateItemTotal(10.0, 2);
        assertEquals(20.0, result);
    }

    @Test
    void testCalculateCartTotal() {
        List<Item> items = List.of(
                new Item(10.0, 2),
                new Item(5.0, 1)
        );

        double result = calculator.calculateCartTotal(items);

        assertEquals(25.0, result);
    }

    @Test
    void testNegativePrice() {
        assertThrows(IllegalArgumentException.class, () -> {
            calculator.calculateItemTotal(-1.0, 2);
        });
    }

    @Test
    void testNegativeQuantity() {
        assertThrows(IllegalArgumentException.class, () -> {
            calculator.calculateItemTotal(10.0, -2);
        });
    }
}