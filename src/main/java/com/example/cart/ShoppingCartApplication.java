package com.example.cart;

import com.example.cart.model.Item;
import com.example.cart.service.CartCalculator;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.ResourceBundle;
import java.util.Scanner;

public class ShoppingCartApplication {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("en = English");
        System.out.println("fi = Finnish");
        System.out.println("sv = Swedish");
        System.out.println("ja = Japanese");
        System.out.print("Choose language: ");

        String lang = scanner.nextLine();

        Locale locale;

        switch (lang) {
            case "fi":
                locale = new Locale("fi", "FI");
                break;
            case "sv":
                locale = new Locale("sv", "SE");
                break;
            case "ja":
                locale = new Locale("ja", "JP");
                break;
            default:
                locale = new Locale("en", "US");
        }

        ResourceBundle messages = ResourceBundle.getBundle("MessagesBundle", locale);

        CartCalculator calculator = new CartCalculator();
        System.out.print(messages.getString("enter.number.of.items") + " ");
        int itemCount = scanner.nextInt();

        List<Item> items = new ArrayList<>();

        for (int i = 0; i < itemCount; i++) {
            System.out.println(messages.getString("item.label") + " " + (i + 1));

            System.out.print(messages.getString("enter.price") + " ");
            double price = scanner.nextDouble();

            System.out.print(messages.getString("enter.quantity") + " ");
            int quantity = scanner.nextInt();

            items.add(new Item(price, quantity));

            double itemTotal = calculator.calculateItemTotal(price, quantity);
            System.out.println(messages.getString("item.total") + " " + itemTotal);
        }

        double total = calculator.calculateCartTotal(items);
        System.out.println(messages.getString("cart.total") + " " + total);
    }
}