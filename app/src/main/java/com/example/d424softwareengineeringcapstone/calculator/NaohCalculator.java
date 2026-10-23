package com.example.d424softwareengineeringcapstone.calculator;

public class NaohCalculator extends SapCalculator {

    public NaohCalculator(double sapValue) {
        super(sapValue);
    }

    @Override
    public double calculateLye(double oilAmount, double superfatPct) {
        return sapValue * oilAmount * (1.0 - superfatPct / 100.0);
    }

    @Override
    public String getLabel() {
        return "NaOH";
    }
}