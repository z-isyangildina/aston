package org.example;

import lesson_7.AreaTriangle;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class AreaTriangleJUnitTest {
    @Test
    void testValidTriangle() {
        assertEquals(6.0, AreaTriangle.calculate(3, 4, 5), 0.001);
    }

    @Test
    void testInvalidTriangleSides() {
        assertThrows(IllegalArgumentException.class, () -> AreaTriangle.calculate(1, 2, 10));
    }

    @Test
    void testNegativeSide() {
        assertThrows(IllegalArgumentException.class, () -> AreaTriangle.calculate(-3, 4, 5));
    }
}
