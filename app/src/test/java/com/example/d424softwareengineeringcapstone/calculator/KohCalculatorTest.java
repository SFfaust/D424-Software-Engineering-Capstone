package com.example.d424softwareengineeringcapstone.calculator;

import junit.framework.TestCase;

public class KohCalculatorTest extends TestCase {

    public void testCalculateLye() {
        KohCalculator calc = new KohCalculator(0.406);
        double result = calc.calculateLye(500, 5);
        assertEquals(192.85, result, 0.001);
        result = calc.calculateLye(1000, 0);
        assertEquals(406.0, result, 0.001);
        result = calc.calculateLye(1000, 100);
        assertEquals(0.0, result, 0.001);
        result = calc.calculateLye(0, 5);
        assertEquals(0.0, result, 0.001);
    }

    public void testGetLabel() {
        KohCalculator calc = new KohCalculator(0.406);
        assertEquals("KOH", calc.getLabel());
    }
}