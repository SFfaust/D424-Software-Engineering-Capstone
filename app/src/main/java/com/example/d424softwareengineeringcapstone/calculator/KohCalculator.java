package com.example.d424softwareengineeringcapstone.calculator;

public class KohCalculator extends SapCalculator {

    public KohCalculator(double sapValue) {
        super(sapValue);
    }

    @Override
    public double calculateLye(double oilAmount, double superfatPct) {
        double sap = sapValue;
        double oil = oilAmount;
        double sf = superfatPct;
        return sap * oil * (1.0 - sf / 100.0);
    }

    @Override
    public String getLabel() {
        return "KOH";
    }
}