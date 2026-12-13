package org.example;

import lesson_7.Factorial;
import org.testng.Assert;
import org.testng.annotations.Test;

public class FactorialTestNGTest {
    @Test
    public void testFactorialPositive() {
        Assert.assertEquals(Factorial.calculate(5), 120L);
    }

    @Test
    public void testFactorialZero() {
        Assert.assertEquals(Factorial.calculate(0), 1L);
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testFactorialNegative() {
        Factorial.calculate(-7);
    }
}
