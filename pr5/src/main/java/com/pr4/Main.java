package com.pr4;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<String> samples = List.of(
                "abcTESTabc",
                "abcTES",
                "abcTE",
                "abcT",
                "abcdef",
                "TTEST",
                "TEST",
                ""
        );

        System.out.println("=== Робота скінченного автомата для пошуку слова \"TEST\" ===");
        for (String sample : samples) {
            State finalState = TestAutomaton.evaluate(sample);
            System.out.printf("Вхідний рядок: %-14s -> Кінцевий стан: %-2s (Знайдено TEST: %s)%n",
                    "'" + sample + "'",
                    finalState,
                    finalState == State.F ? "Так" : "Ні");
        }
    }
}
