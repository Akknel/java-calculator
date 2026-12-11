package io.github.akknel.calculator.operation;

import java.math.BigDecimal;
import java.util.function.BinaryOperator;

public enum Operation {
    ADD('+', (a, b) -> a.add(b)),
    SUBTRACT( '-', (a, b) -> a.subtract(b)),
    MULTIPLY('*', (a, b) -> a.multiply(b));

    private final char symbol;
    private final BinaryOperator<BigDecimal> calculation;

    Operation(char symbol, BinaryOperator<BigDecimal> calculation) {
        this.symbol = symbol;
        this.calculation = calculation;
    }

    public char getSymbol() {
        return symbol;
    }

    public BigDecimal calculate (BigDecimal num1, BigDecimal num2) {
        return calculation.apply(num1, num2);
    }
}
