package game.weapons;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import edu.monash.fit2099.engine.weapons.IntrinsicWeapon;
import game.grounds.Fire;
import game.utils.Ability;

import java.util.Random;

public class FurnaceWeapon extends IntrinsicWeapon {

    private final int EXPLOSISON_DAMAGE = 50;
    private final int EXPLOSION_RATE = 10;

    public FurnaceWeapon() {
        super(100, "stomp", 5);
    }

    @Override
    public String attack(Actor attacker, Actor target, GameMap map) {
        String result = super.attack(attacker, target, map);
        Random rand = new Random();
        if (!(rand.nextInt(100) < EXPLOSION_RATE)) {
            return result + "\n" + attacker + " misses the explosion";
        }

        Location here = map.locationOf(attacker);
        for (Exit exit: here.getExits()) {
            if (exit.getDestination().containsAnActor()) {
                exit.getDestination().getActor().hurt(EXPLOSISON_DAMAGE);
            }

            if (exit.getDestination().getGround().hasCapability(Ability.BURNABLE)) {
                exit.getDestination().setGround(new Fire(exit.getDestination().getGround(), map));
            }
        }
        return result + "\n" + attacker + "'s stomp has cause a shockwave to the surrounding";
    }
}
