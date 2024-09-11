package game.weapons;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.positions.GameMap;

public class LifeStealWeaponArt implements WeaponArt{

    private static final int MANA_COST = 10;
    private static final int HEAL_AMOUNT = 20;

    @Override
    public int getManaRequired() {
        return MANA_COST;
    }

    @Override
    public String specialEffect(Actor attacker, Actor target, GameMap map) {
        attacker.heal(HEAL_AMOUNT);
        attacker.modifyAttribute(BaseActorAttributes.MANA, ActorAttributeOperations.DECREASE, MANA_COST);
        return "Lifesteal applied: Healed " + HEAL_AMOUNT + "HP.";
    }

    @Override
    public String getName() {
        return "Lifesteal";
    }
}
