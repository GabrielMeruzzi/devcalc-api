package org.example.devcalc;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CalculatorServiceTest {
    @Test
    void testAdd() {
        assertEquals(8.0, CalculatorService.add(3, 5));
    }

    @Test
    void testSubtract() {
        assertEquals(2.0, CalculatorService.subtract(5, 3));
    }

    @Test
    void testMultiply() {
        assertEquals(15.0, CalculatorService.multiply(3, 5));
    }

    @Test
    void testDivide() {
        assertEquals(2.0, CalculatorService.divide(10, 5));
    }

    @Test
    void testDivideByZeroThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> CalculatorService.divide(5, 0));
    }

    @Test
    void testNaNThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> CalculatorService.add(Double.NaN, 5));
    }
}
