package game.character;

import game.weapon.Bow;

public class Queen extends Character {
    
    public Queen() {
        super(new Bow());
    }

    @Override
    public void fight() {
        System.out.println("I am a Queen");
        useWeapon();
    }
}
