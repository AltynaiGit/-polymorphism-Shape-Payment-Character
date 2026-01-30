package org.example;

public class Archer extends Character{
    public Archer(int health) {
        super(health);
    }

    @Override
    void attack() {
        System.out.println("Лучник атакует с расстояния. Здоровье: " + health);
    }
}
