package org.example;

import lesson_7.СomparisonOfNumbers;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class СomparisonOfNumbersJUnitTest {
    @Test
    void testGreater() {
        assertEquals("7 больше 5", СomparisonOfNumbers.compare(7, 5));
    }

    @Test
    void testLess() {
        assertEquals("3 меньше 4", СomparisonOfNumbers.compare(3, 4));
    }

    @Test
    void testEqual() {
        assertEquals("6 равно 6", СomparisonOfNumbers.compare(6, 6));
    }
}
