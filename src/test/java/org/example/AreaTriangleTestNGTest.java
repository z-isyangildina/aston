package org.example;

import lesson_7.AreaTriangle;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AreaTriangleTestNGTest {
    @Test
    public void testValidTriangle() {
        Assert.assertEquals(AreaTriangle.calculate(3, 4, 5), 6.0, 0.001);
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testInvalidTriangleSides() {
        AreaTriangle.calculate(1, 2, 10);
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testNegativeSide() {
        AreaTriangle.calculate(-3, 4, 5);
    }
}
