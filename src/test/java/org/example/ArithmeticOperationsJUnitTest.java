package org.example;

import lesson_7.ArithmeticOperations;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class ArithmeticOperationsJUnitTest {
    @Test
    void testAdd() {
        assertEquals(12, ArithmeticOperations.add(7, 5));
    }

    @Test
    void testSubtract() {
        assertEquals(10, ArithmeticOperations.subtract(14, 4));
    }

    @Test
    void testMultiply() {
        assertEquals(40, ArithmeticOperations.multiply(8, 5));
    }

    @Test
    void testDivide() {
        assertEquals(3.5, ArithmeticOperations.divide(7, 2), 0.001);
    }

    @Test
    void testDivideByZero() {
        assertThrows(ArithmeticException.class, () -> ArithmeticOperations.divide(10, 0));
    }
}
