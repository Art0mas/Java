package com.pr3.processing.model;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.SuperBuilder;

@Data
@SuperBuilder
@EqualsAndHashCode(callSuper = true)
public class Electronics extends Product {
    private String brand;
    private int warrantyMonths;

    @Override
    public String toString() {
        return String.format("[Електроніка | %s] %s — %.2f грн (Бренд: %s, Гарантія: %d міс.)",
                getId(), getName(), getPrice(), brand, warrantyMonths);
    }
}
