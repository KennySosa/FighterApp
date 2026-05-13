package com.pularsight;

public class Saiyan extends Fighter {

    private boolean transformed = false;

    public Saiyan(String name, int powerLevel, int health) {
        super(name, powerLevel, health);
    }

    @Override
    void specialAblily() {

    }

    public void transform() {
        if (!transformed) {
            int newPowerLevel = getPowerLevel() * 2;
            setPowerLevel(newPowerLevel);
            transformed = true;
            System.out.println(getName() + " transforms into Super Saiyan!");
            System.out.println("New power level: " + getPowerLevel());
        } else {
            System.out.println(getName() + " is already transformed!");
        }
    }

    public boolean isTransformed() {
        return transformed;
    }
}