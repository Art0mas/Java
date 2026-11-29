package com.pr3.processing.model;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.SuperBuilder;

@Data
@SuperBuilder
@EqualsAndHashCode(callSuper = true)
public class Clothing extends Product {
    private String size;
    private String material;

    @Override
    public String toString() {
        return String.format("[Одяг | %s] %s — %.2f грн (Розмір: %s, Матеріал: %s)",
                getId(), getName(), getPrice(), size, material);
    }
}
