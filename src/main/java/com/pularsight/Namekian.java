package com.pularsight;

public class Namekian extends Fighter {

    public Namekian(String name, int powerLevel, int health) {
        super(name, powerLevel, health);

    }

    @Override
    void specialAblily() {

    }

    public void regenerate() {
        int healAmount = getMaxHealth() / 4;
        int newHealth = getHealth() + healAmount;
        if (newHealth > getMaxHealth()) newHealth = getMaxHealth();
        setHealth(newHealth);
        System.out.println(getName() + " regenerates! Health restored to: " + getHealth());
    }
}