package org.example;

public class Mage extends Character{

    public Mage(int health) {
        super(health);
    }

    @Override
    void attack() {
        System.out.println("Маг использует магическую атаку. Здоровье: " + health);
    }
}
