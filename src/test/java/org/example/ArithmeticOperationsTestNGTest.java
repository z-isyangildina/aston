package org.example;

import lesson_7.ArithmeticOperations;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ArithmeticOperationsTestNGTest {
    @Test
    public void testAdd() {
        Assert.assertEquals(ArithmeticOperations.add(10, 5), 15);
    }

    @Test
    public void testSubtract() {
        Assert.assertEquals(ArithmeticOperations.subtract(10, 5), 5);
    }

    @Test
    public void testMultiply() {
        Assert.assertEquals(ArithmeticOperations.multiply(10, 5), 50);
    }

    @Test
    public void testDivide() {
        Assert.assertEquals(ArithmeticOperations.divide(5, 2), 2.5, 0.001);
    }

    @Test(expectedExceptions = ArithmeticException.class)
    public void testDivideByZero() {
        ArithmeticOperations.divide(10, 0);
    }
}
