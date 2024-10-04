package game.weapons;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import edu.monash.fit2099.engine.weapons.IntrinsicWeapon;
import game.grounds.Fire;
import game.utils.Ability;

import java.util.Random;

/**
 * A class that represents the Stomp action.
 * @author Tan Wei Liang
 * @version 1.0
 * @since 2024-09-01
 */
public class Stomp extends IntrinsicWeapon {

    /**
     * Attribute representing 100 percent
     */
    private final int HUNDRED_PERCENT = 100;

    /**
     * The chance of explosion when the stomp action is executed
     */
    private final int CHANCE_OF_EXPLOSION = 10;

    /**
     * Damage from the explosion
     */
    private final int EXPLOSION_DAMAGE = 50;


    /**
     * Constructor for stomp.
     */
    public Stomp() {
        super(100, "stomps", 5);
    }


    /**
     * Attack the target with the stomp action.
     * @param attacker the Actor attacking
     * @param target the Actor being attacked
     * @param map the GameMap containing the Actors
     * @return a string describing the attack
     */
    @Override
    public String attack(Actor attacker, Actor target, GameMap map) {
        String result = super.attack(attacker, target, map);
        Random rand = new Random();
        if (!(rand.nextInt(HUNDRED_PERCENT) < CHANCE_OF_EXPLOSION)) {
            return result + "\n" + attacker + " misses the explosion";
        }

        Location here = map.locationOf(attacker);

        for (Exit exit: here.getExits()) {
            if (exit.getDestination().containsAnActor()) {
                exit.getDestination().getActor().hurt(EXPLOSION_DAMAGE);
                if (exit.getDestination().getGround().hasCapability(Ability.BURNABLE)) {
                    System.out.println(exit.getDestination().getGround());
                    exit.getDestination().setGround(new Fire(exit.getDestination().getGround(), map));
                }
            }
        }
        return result + "\n" + attacker + "'s stomp has resulted in a shockwave";

//        Random rand = new Random();
//        String result = "";
//
//
//        if (!(rand.nextInt(HUNDRED_PERCENT) < this.hitRate)) {
//            return attacker + " misses the stomp on " + target + ".";
//        }
//
//        target.hurt(damage);
//        result = String.format("%s %s %s for %d damage", attacker, verb, target, damage);
//        if (!target.isConscious()) {
//            result += "\n" + target.unconscious(attacker, map) + "\n";
//        }
//
//        if (rand.nextInt(HUNDRED_PERCENT) < CHANCE_OF_EXPLOSION) {
//            ExplosionAction explosion = new ExplosionAction(attacker);
//            result += "\n" + explosion.execute(attacker, map);
//        }
//
//        return result;
    }

}


