package com.pr3.processing.internal;

import com.pr3.processing.exception.OrderProcessingException;
import com.pr3.processing.model.Product;

public class OrderValidator {
    public static <T extends Product> void validate(T product) {
        if (product == null) {
            throw new OrderProcessingException("Об'єкт замовлення не може бути null.");
        }
        if (product.getPrice() <= 0) {
            throw new OrderProcessingException("Некоректна ціна товару: " + product.getPrice());
        }
        if (product.getName() == null || product.getName().isBlank()) {
            throw new OrderProcessingException("Назва товару не може бути порожньою.");
        }
    }
}
