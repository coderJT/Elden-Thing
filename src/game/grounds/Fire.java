package game.grounds;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import game.utils.Ability;
import game.actions.BurnAction;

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
     * Constructor.
     * @param originalGround the original ground before the fire is created
     * @param map the map that the fire is on
     */
    public Fire(Ground originalGround, GameMap map) {
        super('w', "Fire");
        this.turn = BEGINNING_TICK;
        this.originalGround = originalGround;
        this.map = map;
        this.addCapability(Ability.BURNABLE);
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
                burnAttack(location.getActor());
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

    /**
     * Apply burn damage to the Actor if the Actor is burnable
     * @param actor The actor that will be burned
     */
    public void burnAttack(Actor actor) {
        if (actor.hasCapability(Ability.BURNABLE)){
            BurnAction burnAction = new BurnAction(actor);
            burnAction.execute(actor,this.map);

        }
    }
}
