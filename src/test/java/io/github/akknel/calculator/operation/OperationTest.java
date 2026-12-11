package io.github.akknel.calculator.operation;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.function.BinaryOperator;

import static org.junit.jupiter.api.Assertions.*;

class OperationTest {
    @Test
    void add_decimals_returnsExactSum() {
        BigDecimal res = Operation.ADD.calculate(new BigDecimal("0.1"), new BigDecimal("0.2"));

        assertEquals(new BigDecimal("0.3"), res);
    }

    @Test
    void subtract_decimals_returnsExactSum() {
        BigDecimal res = Operation.SUBTRACT.calculate(new BigDecimal("0.5"), new BigDecimal("0.3"));

        assertEquals(new BigDecimal("0.2"), res);
    }

    @Test
    void multiply_decimals_returnsExactSum() {
        BigDecimal res = Operation.MULTIPLY.calculate(new BigDecimal("0.4"), new BigDecimal("0.3"));

        assertEquals(new BigDecimal("0.12"), res);
    }
}