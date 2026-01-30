package org.example;

public class Main {
    public static void main(String[] args){
     Character[] Character = {
       new Archer(90),
       new Warrior(93),
       new Mage(95)
     };

     for (Character character : Character) {
       character.attack();
     }
    }
}
