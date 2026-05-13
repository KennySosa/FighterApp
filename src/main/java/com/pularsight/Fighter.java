package com.pularsight;

public abstract class Fighter {
    private String name;
    private int powerLevel;
    private int health;
    private int maxHealth;


    public Fighter(String name, int powerLevel, int health) {
        this.name = name;
        this.powerLevel = powerLevel;
        this.health = health;
        this.maxHealth = health;
    }
    abstract void specialAblily();

    public void attack(Fighter target) {
        int damage = powerLevel / 100;
        System.out.println(name + " attacks " + target.getName() + " with power level " + powerLevel + "!");
        target.takeDamage(damage);
    }

    public void takeDamage(int damage) {
        health -= damage;
        if (health < 0) health = 0;
        System.out.println(name + " takes " + damage + " damage. Health left: " + health);
    }

    public boolean isAlive() {
        return health > 0;
    }

    public String getName()             { return name; }
    public int getPowerLevel()          { return powerLevel; }
    public void setPowerLevel(int p)    { this.powerLevel = p; }
    public int getHealth()              { return health; }
    public void setHealth(int h)        { this.health = h; }
    public int getMaxHealth()           { return maxHealth; }

    @Override
    public String toString() {
        return name + " | Power: " + powerLevel + " | HP: " + health;

    }
}