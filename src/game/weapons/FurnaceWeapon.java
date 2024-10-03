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

    private final int EXPLOSION_DAMAGE;

    private final int EXPLOSION_RATE;

    public FurnaceWeapon() {
        super(100, "stomps", 5);
        this.EXPLOSION_DAMAGE = 50;
        this.EXPLOSION_RATE = 10;
    }

    @Override
    public String attack(Actor attacker, Actor target, GameMap map) {
        String result = super.attack(attacker, target, map);
        Random rand = new Random();
        int limit = 100;
        if (!(rand.nextInt(limit) < this.EXPLOSION_RATE)) {
            return result + "\n" + attacker + " misses the explosion";
        }

        Location here = map.locationOf(attacker);

        for (Exit exit: here.getExits()) {
            if (exit.getDestination().containsAnActor()) {
                exit.getDestination().getActor().hurt(EXPLOSION_DAMAGE);
                if (exit.getDestination().getGround().hasCapability(Ability.BURNABLE)) {
                    exit.getDestination().setGround(new Fire(exit.getDestination().getGround(), map));
                }
            }
        }
        return result + "\n" + attacker + "'s stomp has resulted in a shockwave";
    }
}

