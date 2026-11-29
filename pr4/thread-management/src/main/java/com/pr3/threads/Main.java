package com.pr3.threads;

import com.github.javafaker.Faker;
import com.pr3.processing.exception.OrderProcessingException;
import com.pr3.processing.model.Clothing;
import com.pr3.processing.model.Electronics;
import com.pr3.processing.model.Product;
import com.pr3.processing.service.OrderProcessor;
import com.pr3.storage.OrderRepository;

import java.util.List;
import java.util.Locale;

public class Main {
    public static void main(String[] args) {
        Faker faker = new Faker(new Locale("uk"));
        OrderRepository<Product> repository = new OrderRepository<>();
        OrderExecutionManager executionManager = new OrderExecutionManager();

        for (int i = 1; i <= 3; i++) {
            Electronics electronics = Electronics.builder()
                    .id("EL-" + i)
                    .name(faker.commerce().productName())
                    .price(Double.parseDouble(faker.commerce().price(1500.0, 25000.0).replace(",",
                         ".")))
                    .brand(faker.company().name())
                    .warrantyMonths(24)
                    .build();
            repository.addOrder(electronics);

            Clothing clothing = Clothing.builder()
                    .id("CL-" + i)
                    .name(faker.commerce().material() + " " + faker.commerce().productName())
                    .price(Double.parseDouble(faker.commerce().price(400.0, 4500.0).replace(",", 
                        ".")))
                    .size(faker.options().option("S", "M", "L", "XL"))
                    .material(faker.commerce().material())
                    .build();
            repository.addOrder(clothing);
        }

        List<Product> allOrders = repository.getAllOrders();
        double totalCatalogAmount = allOrders.stream().mapToDouble(Product::getPrice).sum();

        System.out.println("\n================ УСІ ЗГЕНЕРОВАНІ ЗАМОВЛЕННЯ ================");
        for (int i = 0; i < allOrders.size(); i++) {
            System.out.printf("  %d. %s%n", i + 1, allOrders.get(i));
        }
        System.out.printf("  Підсумок по каталогу: позицій — %d, загальна сума — %.2f грн%n",
                allOrders.size(), totalCatalogAmount);

        List<Product> electronicsOnly = repository.filterOrders(p -> p instanceof Electronics);
        double electronicsSum = electronicsOnly.stream().mapToDouble(Product::getPrice).sum();
        System.out.println("\n======== БАГАТОПОТОКОВА ОБРОБКА (ЕЛЕКТРОНІКА) ========");
        executionManager.processConcurrently(electronicsOnly, OrderProcessor::processOrder);
        System.out.printf("  Підсумок по категорії «Електроніка»: %d позицій на суму %.2f грн%n",
                electronicsOnly.size(), electronicsSum);

        List<Product> clothingOnly = repository.filterOrders(p -> p instanceof Clothing);
        double clothingSum = clothingOnly.stream().mapToDouble(Product::getPrice).sum();
        System.out.println("\n====== ОБРОБКА ЗАМОВЛЕНЬ (ОДЯГ — METHOD REFERENCE) ======");
        executionManager.processAllWithReference(clothingOnly);
        System.out.printf("  Підсумок по категорії «Одяг»: %d позицій на суму %.2f грн%n",
                clothingOnly.size(), clothingSum);

        System.out.println("\n============ ПЕРЕВІРКА ОБРОБКИ ВИКЛЮЧЕННЯ =============");
        try {
            Electronics invalidProduct = Electronics.builder()
                    .id("ERR-1")
                    .name("Дефектний товар")
                    .price(-100.0)
                    .brand("Unknown")
                    .warrantyMonths(0)
                    .build();
            System.out.printf("  • Тестування об'єкта %s (ціна: %.2f грн)...%n",
                    invalidProduct.getId(), invalidProduct.getPrice());
            OrderProcessor.processOrder(invalidProduct);
        } catch (OrderProcessingException e) {
            System.out.println("  [OK] Виключення успішно перехоплено: " + e.getMessage());
            System.out.println("  [OK] Система продовжила роботу без аварійного завершення.");
        }

        System.out.println("\n=================== ПІДСУМКОВИЙ ЗВІТ ===================");
        System.out.printf("  • Усього замовлень у сховищі: %d%n", allOrders.size());
        System.out.printf("  • Замовлень категорії «Електроніка»: %d (%.2f грн)%n",
                 electronicsOnly.size(), electronicsSum);
        System.out.printf("  • Замовлень категорії «Одяг»: %d (%.2f грн)%n", clothingOnly.size(),
                 clothingSum);
        System.out.printf("  • Загальна вартість усіх замовлень: %.2f грн%n", totalCatalogAmount);
        System.out.println("=========================================================");
    }
}
