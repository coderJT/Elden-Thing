package game.weapons;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;

public interface WeaponArt {
    int getManaRequired();

    String specialEffect(Actor attacker, Actor target, GameMap map);

    String getName();
}
