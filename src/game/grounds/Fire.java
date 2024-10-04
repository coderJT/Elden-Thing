package game.grounds;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import game.utils.Ability;

/**
 * A class that represents Fire in the game.
 * Fire is a type of Ground that can burn an Actor that is burnable.
 * Fire will last for 5 turns and will disappear after that.
 * @author Tan Wei Liang
 * @version 1.0
 * @since 2024-09-02
 */
public class Fire extends Ground {

    /**
     * The original ground before the fire is created
     */
    private Ground originalGround;

    /**
     * The map that the fire is on
     */
    private GameMap map;

    /**
     * The moment that the fire is created
     */
    private int turn;

    /**
     * The number of turns that the fire will last
     */
    private final int TURNS_TO_LAST = 5;

    /**
     * The tick that the fire will start to burn the Actor
     */
    private final int START_BURN_TICK = 2;

    /**
     * The beginning tick of the fire
     */
    private final int BEGINNING_TICK = 0;

    /**
     * Damage by the fire
     */
    private int damage;

    /**
     * Constructor.
     * @param originalGround the original ground before the fire is created
     * @param map the map that the fire is on
     */
    public Fire(Ground originalGround, GameMap map, int damage) {
        super('w', "Fire");
        this.turn = BEGINNING_TICK;
        this.originalGround = originalGround;
        this.map = map;
        this.damage = damage;
    }

    /**
     * Tick method for Fire
     * @param location The location of the fire
     */
    @Override
    public void tick(Location location) {
        turn++;

        // burn damage will happen on a burnable Actor at the following tick after the fire is created
        if (turn >= START_BURN_TICK && turn <= TURNS_TO_LAST && location.containsAnActor()) {
            if (location.getActor().hasCapability(Ability.BURNABLE)){
                location.getActor().hurt(damage);
            }
        }

        if (turn > TURNS_TO_LAST) {
            location.setGround(originalGround);
        }
    }

    /**
     * Check if the Actor can enter the ground before the fire is created
     * @param actor The actor that wants to enter the Fire
     * @return true if the Actor can enter the Fire, false otherwise
     */
    @Override
    public boolean canActorEnter(Actor actor) {
        return originalGround.canActorEnter(actor);
    }
}
