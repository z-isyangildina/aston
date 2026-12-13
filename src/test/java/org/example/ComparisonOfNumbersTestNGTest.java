package org.example;

import lesson_7.СomparisonOfNumbers;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ComparisonOfNumbersTestNGTest {
    @Test
    public void testGreater() {
        Assert.assertEquals(СomparisonOfNumbers.compare(10, 5), "10 больше 5");
    }

    @Test
    public void testLess() {
        Assert.assertEquals(СomparisonOfNumbers.compare(3, 8), "3 меньше 8");
    }

    @Test
    public void testEqual() {
        Assert.assertEquals(СomparisonOfNumbers.compare(7, 7), "7 равно 7");
    }
}
