package org.example;

abstract class Character{
    public int health;

    public Character(int health) {
        this.health = health;
    }

    abstract void attack();
}
