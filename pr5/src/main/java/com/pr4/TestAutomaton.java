package com.pr4;

public class TestAutomaton {

    public static State evaluate(String input) {
        if (input == null) {
            return State.S;
        }

        State currentState = State.S;

        for (int i = 0; i < input.length(); i++) {
            char ch = input.charAt(i);
            currentState = nextState(currentState, ch);
        }

        return currentState;
    }

    public static State nextState(State currentState, char symbol) {
        return switch (currentState) {
            case S -> (symbol == 'T') ? State.ONE : State.S;
            case ONE -> {
                if (symbol == 'E') {
                    yield State.TWO;
                } else if (symbol == 'T') {
                    yield State.ONE;
                } else {
                    yield State.S;
                }
            }
            case TWO -> {
                if (symbol == 'S') {
                    yield State.THREE;
                } else if (symbol == 'T') {
                    yield State.ONE;
                } else {
                    yield State.S;
                }
            }
            case THREE -> (symbol == 'T') ? State.F : State.S;
            case F -> State.F;
        };
    }

    public static boolean containsTest(String input) {
        return evaluate(input) == State.F;
    }
}
