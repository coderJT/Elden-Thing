package game.weapons;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.weapons.IntrinsicWeapon;
import game.effects.PoisonEffect;
import game.utils.Ability;

import java.util.Random;

public class Sting extends IntrinsicWeapon {

    private final int HUNDRED_PERCENT = 100;
    private final int POISON_CHANCE = 30;
    private final int POISON_DAMAGE = 10;

    /**
    * Constructor for Sting.
    */
    public Sting() {
        super(20, "stings", 25);
    }

    @Override
    public String attack(Actor attacker, Actor target, GameMap map) {
        Random rand = new Random();
        if (!(rand.nextInt(HUNDRED_PERCENT) < this.hitRate)) {
            return attacker + " misses " + target + ".";
        }

        target.hurt(damage);

        if (rand.nextInt(HUNDRED_PERCENT) < POISON_CHANCE && target.hasCapability(Ability.CAN_BE_POISONED)) {
            //System.out.println("manfly poisoning tarnished");
            target.addStatusEffect(new PoisonEffect(POISON_DAMAGE));

        }

        return String.format("%s %s %s for %d damage", attacker, verb, target, damage);
    }
}
