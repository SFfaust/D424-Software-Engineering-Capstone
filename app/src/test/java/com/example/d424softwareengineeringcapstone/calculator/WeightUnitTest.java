package com.example.d424softwareengineeringcapstone.calculator;

import com.example.d424softwareengineeringcapstone.entities.WeightUnit;

import junit.framework.TestCase;

public class WeightUnitTest extends TestCase {

    public void testToGrams() {
        assertEquals(100.0, WeightUnit.toGrams(100.0, WeightUnit.GRAMS), 0.001);
        assertEquals(28.349523125, WeightUnit.toGrams(1.0, WeightUnit.OUNCES), 0.001);
        assertEquals(453.59237, WeightUnit.toGrams(1.0, WeightUnit.POUNDS), 0.001);
        assertEquals(2 * 28.349523125, WeightUnit.toGrams(2.0, WeightUnit.OUNCES), 0.001);
    }

    public void testFromGrams() {
        assertEquals(100.0, WeightUnit.fromGrams(100.0, WeightUnit.GRAMS), 0.001);
        assertEquals(1.0, WeightUnit.fromGrams(28.349523125, WeightUnit.OUNCES), 0.001);
        assertEquals(1.0, WeightUnit.fromGrams(453.59237, WeightUnit.POUNDS), 0.001);
    }

    public void testRoundTrip() {
        double value = 123.45;
        for (WeightUnit unit : WeightUnit.values()) {
            double grams = WeightUnit.toGrams(value, unit);
            double back = WeightUnit.fromGrams(grams, unit);
            assertEquals(value, back, 0.0001);
        }
    }

    public void testLabels() {
        assertEquals("Grams", WeightUnit.GRAMS.getLabel());
        assertEquals("Ounces", WeightUnit.OUNCES.getLabel());
        assertEquals("Pounds", WeightUnit.POUNDS.getLabel());
    }
}