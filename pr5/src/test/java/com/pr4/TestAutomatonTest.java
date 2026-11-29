package com.pr4;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.NullSource;

class TestAutomatonTest {

    @ParameterizedTest(name = "[{index}] Рядок \"{0}\" -> очікуваний стан: {1}")
    @CsvSource(value = {
            "'', S",
            "'abcdef', S",
            "'test', S",
            "'abcT', ONE",
            "'abcTE', TWO",
            "'abcTES', THREE",
            "'TEST', F",
            "'abcTESTabc', F",
            "'TESTxyz', F",
            "'xyzTEST', F",
            "'TTEST', F",
            "'TETEST', F",
            "'TEST12345', F",
            "'abcTEabc', S",
            "'abcTESabc', S"
    })
    void shouldReturnExpectedFinalState(String input, State expectedState) {
        State actualState = TestAutomaton.evaluate(input);
        Assertions.assertEquals(expectedState, actualState,
                () -> "Неправильний кінцевий стан для рядка: " + input);
    }

    @ParameterizedTest(name = "[{index}] Перевірка наявності TEST у рядку \"{0}\" -> {1}")
    @CsvSource(value = {
            "'abcTESTabc', true",
            "'TEST', true",
            "'abcTES', false",
            "'', false"
    })
    void shouldDetectWordTest(String input, boolean expectedResult) {
        Assertions.assertEquals(expectedResult, TestAutomaton.containsTest(input));
    }

    @ParameterizedTest(name = "[{index}] Обробка null на вході -> стан S")
    @NullSource
    void shouldReturnInitialStateForNull(String input) {
        Assertions.assertEquals(State.S, TestAutomaton.evaluate(input));
    }
}
