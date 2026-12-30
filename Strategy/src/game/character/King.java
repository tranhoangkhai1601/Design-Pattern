package game.character;

import game.weapon.Knife;

public class King extends Character{
    
    public King() {
        super(new Knife());
    }

    @Override
    public void fight() {
        System.out.println("I am a King");
        useWeapon();
    }
}
