package com.example.d424softwareengineeringcapstone.entities;

public enum WeightUnit {
    GRAMS("Grams", 1.0),
    OUNCES("Ounces", 28.349523125),
    POUNDS("Pounds", 453.59237);

    private final String label;
    private final double gramsPerUnit;

    WeightUnit(String label, double gramsPerUnit) {
        this.label = label;
        this.gramsPerUnit = gramsPerUnit;
    }

    public String getLabel() {
        return label;
    }

    public double getGramsPerUnit() {
        return gramsPerUnit;
    }

    public static double toGrams(double value, WeightUnit unit) {
        return value * unit.gramsPerUnit;
    }

    public static double fromGrams(double grams, WeightUnit unit) {
        return grams / unit.gramsPerUnit;
    }

    @Override
    public String toString() {
        return label;
    }
}