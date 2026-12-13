package org.example;


import lesson_7.Factorial;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class FactorialJUnitTest {
    @Test
    void testFactorialPositive() {
        assertEquals(120, Factorial.calculate(5));
    }

    @Test
    void testFactorialLimitValue() {
        assertEquals(1, Factorial.calculate(0));
    }

    @Test
    void testFactorialNegative() {
        assertThrows(IllegalArgumentException.class, () -> Factorial.calculate(-3));
    }
}
