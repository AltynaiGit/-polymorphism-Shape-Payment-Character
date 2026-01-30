package org.example;

public class Warrior extends Character{

    public Warrior(int health) {
        super(health);
    }

    @Override
    void attack() {
        System.out.println("Воин наносит сильный удар. Здоровье: " + health);
    }
}
