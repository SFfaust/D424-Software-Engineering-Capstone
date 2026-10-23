package com.example.d424softwareengineeringcapstone.calculator;

public abstract class SapCalculator {
    protected double sapValue;

    public SapCalculator(double sapValue) {
        this.sapValue = sapValue;
    }

    public abstract double calculateLye(double oilAmount, double superfatPct);

    public String getLabel() {
        return "Base";
    }
}