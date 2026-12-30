package game;

import game.character.Character;
import game.character.King;
import game.weapon.Bow;

public class Main {
    public static void main(String[] args) {
        Character player = new King();

        player.fight();
        player.setWeapon(new Bow());
        player.fight();
        player.setWeapon(() -> System.out.println("I am using shotgun"));
        player.fight();
    }
}
