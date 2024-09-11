package game.weapons;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.items.*;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.weapons.Weapon;
import game.utils.Ability;

import java.util.Random;

/**
 * Class representing items that can be used as a weapon.
 */
public class WeaponItem extends Item implements Weapon{
    private static final float DEFAULT_DAMAGE_MULTIPLIER = 1.0f;
    private int damage;
    private int hitRate;
    private final String verb;
    private float damageMultiplier;
    protected WeaponArt weaponArt = null;

    /**
     * Constructor.
     *
     * @param name        name of the item
     * @param displayChar character to use for display when item is on the ground
     * @param damage      amount of damage this weapon does
     * @param verb        verb to use for this weapon, e.g. "hits", "zaps"
     * @param hitRate     the probability/chance to hit the target.
     */
    public WeaponItem(String name, char displayChar, int damage, String verb, int hitRate, WeaponArt weaponArt) {
        super(name, displayChar, true);
        this.damage = damage;
        this.verb = verb;
        this.hitRate = hitRate;
        this.damageMultiplier = DEFAULT_DAMAGE_MULTIPLIER;
        this.addCapability(Ability.CAN_ATTACK);
        this.weaponArt = weaponArt;
    }

    /**
     * The method to illustrate the attack process of the weapon.
     * @param attacker the actor who performed the attack
     * @param target   the actor who is the target of the attack
     * @param map      the map on which the attack was executed
     * @return a string describing the attack
     */
    @Override
    public String attack(Actor attacker, Actor target, GameMap map) {
        Random rand = new Random();
        String result = "";

        if (this.weaponArt != null && attacker.hasAttribute(BaseActorAttributes.MANA)) {
            if (attacker.getAttribute(BaseActorAttributes.MANA) >= this.weaponArt.getManaRequired()) {
                result += weaponArt.specialEffect(attacker, target, map) + '\n';
            }
        }

        if (!(rand.nextInt(100) < this.hitRate)) {
            result += attacker + " misses " + target + ".";
            return result;
        }

        target.hurt(Math.round(damage * damageMultiplier));

        result += String.format("%s %s %s for %d damage", attacker, verb, target, damage);
        return result;
    }
}
