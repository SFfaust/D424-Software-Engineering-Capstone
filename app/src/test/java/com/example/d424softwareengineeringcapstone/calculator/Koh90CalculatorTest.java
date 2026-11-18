package com.example.d424softwareengineeringcapstone.calculator;

import junit.framework.TestCase;

public class Koh90CalculatorTest extends TestCase {

    public void testCalculateLye() {
        Koh90Calculator calc = new Koh90Calculator(0.406);
        double result = calc.calculateLye(500, 5);
        assertEquals(192.85 / 0.9, result, 0.001);
        result = calc.calculateLye(1000, 0);
        assertEquals(406.0 / 0.9, result, 0.001);
        result = calc.calculateLye(1000, 100);
        assertEquals(0.0, result, 0.001);
        result = calc.calculateLye(0, 5);
        assertEquals(0.0, result, 0.001);
    }

    public void testGetLabel() {
        Koh90Calculator calc = new Koh90Calculator(0.406);
        assertEquals("KOH 90%", calc.getLabel());
    }
}