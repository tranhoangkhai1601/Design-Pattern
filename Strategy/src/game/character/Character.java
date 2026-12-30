package game.character;

import game.weapon.WeaponBehavior;

public abstract class Character {
    private WeaponBehavior weapon;
    private int index = 0;

    protected Character(WeaponBehavior w) {
        setWeapon(w);
    }

    public abstract void fight();

    public final void setWeapon(WeaponBehavior w) {
        System.out.println();
        System.out.println(index + ": I am switching weapon...");
        incrementIndex();
        this.weapon = w;
    }

    protected void useWeapon() {
        this.weapon.display();
    }

    private void incrementIndex() {
        this.index += 1;
    }
}
