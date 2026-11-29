package com.pr3.threads;

import com.pr3.processing.model.Product;
import com.pr3.processing.service.OrderProcessor;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

public class OrderExecutionManager {

    public <T extends Product> void processConcurrently(List<T> orders, Consumer<T> action) {
        List<Thread> threads = new ArrayList<>();

        for (T order : orders) {
            Runnable orderTask = () -> action.accept(order);
            Thread thread = new Thread(orderTask, "Worker-" + order.getId());
            threads.add(thread);
            thread.start();
        }

        for (Thread thread : threads) {
            try {
                thread.join();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.err.println("Потік перервано: " + thread.getName());
            }
        }
    }

    public <T extends Product> void processAllWithReference(List<T> orders) {
        orders.forEach(OrderProcessor::processOrder);
    }
}
