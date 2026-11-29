package com.pr3.storage;

import com.pr3.processing.exception.OrderProcessingException;
import com.pr3.processing.model.Product;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class OrderRepository<T extends Product> {
    private final List<T> orders = Collections.synchronizedList(new ArrayList<>());

    public void addOrder(T order) {
        if (order == null) {
            throw new OrderProcessingException("Неможливо зберегти порожнє замовлення (null).");
        }
        orders.add(order);
    }

    public List<T> getAllOrders() {
        synchronized (orders) {
            return new ArrayList<>(orders);
        }
    }

    public List<T> filterOrders(Predicate<T> criteria) {
        synchronized (orders) {
            return orders.stream()
                    .filter(criteria)
                    .collect(Collectors.toList());
        }
    }
}
