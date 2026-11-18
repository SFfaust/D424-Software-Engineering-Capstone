package com.example.d424softwareengineeringcapstone.calculator;

public class Koh90Calculator extends KohCalculator {

    public Koh90Calculator(double sapValue) {
        super(sapValue);
    }

    @Override
    public double calculateLye(double oilAmount, double superfatPct) {
        double kohLye = super.calculateLye(oilAmount, superfatPct);
        return kohLye / 0.9;
    }

    @Override
    public String getLabel() {
        return "KOH 90%";
    }
}