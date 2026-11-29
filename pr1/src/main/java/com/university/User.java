package com.university;

import java.util.ArrayList;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@AllArgsConstructor
public class User {
    @Setter
    private String name;
    private final Cart cart = new Cart();
    private final List<Order> orderHistory = new ArrayList<>();

    public void addOrderToHistory(Order order) {
        orderHistory.add(order);
    }

    public void printOrderHistory() {
        if (orderHistory.isEmpty()) {
            System.out.println("Історія замовлень порожня.");
        } else {
            System.out.println("--- Історія замовлень користувача " + name + " ---");
            for (int i = 0; i < orderHistory.size(); i++) {
                System.out.println("Замовлення #" + (i + 1) + ":");
                System.out.println(orderHistory.get(i));
                System.out.println("-------------------------");
            }
        }
    }
}