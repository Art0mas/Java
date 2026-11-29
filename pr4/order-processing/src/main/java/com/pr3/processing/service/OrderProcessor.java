package com.pr3.processing.service;

import com.pr3.processing.exception.OrderProcessingException;
import com.pr3.processing.internal.OrderValidator;
import com.pr3.processing.model.Product;

public class OrderProcessor<T extends Product> {
    private final T product;

    public OrderProcessor(T product) {
        this.product = product;
    }

    public void process() {
        try {
            OrderValidator.validate(product);
            System.out.printf("  • [%s] Успішно оброблено: %s | Сума: %.2f грн%n",
                    Thread.currentThread().getName(),
                    product.getName(),
                    product.getPrice());
        } catch (OrderProcessingException e) {
            System.err.printf("  • [%s] Помилка валідації замовлення (%s): %s%n",
                    Thread.currentThread().getName(),
                    product != null ? product.getId() : "N/A",
                    e.getMessage());
            throw e;
        }
    }

    public static <U extends Product> void processOrder(U item) {
        new OrderProcessor<>(item).process();
    }

    public T getProduct() {
        return product;
    }
}
