package com.example.d424softwareengineeringcapstone.calculator;

import junit.framework.TestCase;

public class NaohCalculatorTest extends TestCase {

    public void testCalculateLye() {
        NaohCalculator calc = new NaohCalculator(0.135);
        double result = calc.calculateLye(500, 5);
        assertEquals(64.125, result, 0.001);
        result = calc.calculateLye(1000, 0);
        assertEquals(135.0, result, 0.001);
        result = calc.calculateLye(1000, 100);
        assertEquals(0.0, result, 0.001);
        result = calc.calculateLye(0, 5);
        assertEquals(0.0, result, 0.001);
    }

    public void testGetLabel() {
        NaohCalculator calc = new NaohCalculator(0.135);
        assertEquals("NaOH", calc.getLabel());
    }
}