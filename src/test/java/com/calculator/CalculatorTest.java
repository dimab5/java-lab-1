package com.calculator;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {
    private final Calculator calculator = new Calculator();

    @Test
    void chainsOperationsUsingThePreviousResult() throws CalculatorException {
        calculator.setFirstOperand(5);
        assertEquals(8, calculator.calculate('+', 3));
        assertEquals(6, calculator.calculate('-', 2));
        assertEquals(18, calculator.calculate('*', 3));
        assertEquals(4.5, calculator.calculate('/', 4));
    }

    @Test
    void divisionByZeroPreservesResult() {
        calculator.setFirstOperand(7);
        assertThrows(DivisionByZeroException.class, () -> calculator.calculate('/', 0));
        assertEquals(7, calculator.getCurrentResult());
    }

    @Test
    void rejectsUnknownOperation() {
        calculator.setFirstOperand(9);
        assertThrows(UnsupportedCalculatorOperationException.class, () -> calculator.calculate('%', 2));
        assertEquals(9, calculator.getCurrentResult());
    }

    @Test
    void resetClearsResult() {
        calculator.setFirstOperand(-3);
        assertTrue(calculator.hasResult());
        calculator.reset();
        assertFalse(calculator.hasResult());
        assertEquals(0, calculator.getCurrentResult());
    }
}
