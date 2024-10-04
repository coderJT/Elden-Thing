package game.weapons;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.weapons.IntrinsicWeapon;
import game.effects.PoisonEffect;
import game.utils.Ability;

import java.util.Random;

/**
 * A class that represents the Sting intrinsic weapon.
 *
 * @author Tan Wei Liang
 */
public class Sting extends IntrinsicWeapon {

    /**
     * The percentage of 100
     */
    private final int HUNDRED_PERCENT = 100;

    /**
     * The chance of poisoning the target
     */
    private final int POISON_CHANCE = 30;

    /**
     * The damage of the poison
     */
    private final int POISON_DAMAGE = 10;

    /**
    * Constructor for Sting.
    */
    public Sting() {
        super(20, "stings", 25);
    }

    /**
     * Attack the target with the Sting.
     * @param attacker the Actor attacking
     * @param target the Actor being attacked
     * @param map the GameMap containing the Actors
     * @return a string describing the attack
     */
    @Override
    public String attack(Actor attacker, Actor target, GameMap map) {
        Random rand = new Random();
        if (!(rand.nextInt(HUNDRED_PERCENT) < this.hitRate)) {
            return attacker + " misses " + target + ".";
        }

        target.hurt(damage);

        // if target is poisoned, he will be poisoned at the same tick as the damage, accompanied by poison damage at one following tick
        if (rand.nextInt(HUNDRED_PERCENT) < POISON_CHANCE && target.hasCapability(Ability.CAN_BE_POISONED)) {
            target.addStatusEffect(new PoisonEffect(POISON_DAMAGE, 2));

        }

        return String.format("%s %s %s for %d damage", attacker, verb, target, damage);
    }
}
