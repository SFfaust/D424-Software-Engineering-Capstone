package com.example.d424softwareengineeringcapstone.calculator;

public class KohCalculator extends SapCalculator {

    public KohCalculator(double sapValue) {
        super(sapValue);
    }

    @Override
    public double calculateLye(double oilAmount, double superfatPct) {
        return sapValue * oilAmount * (1.0 - superfatPct / 100.0);
    }

    @Override
    public String getLabel() {
        return "KOH";
    }
}