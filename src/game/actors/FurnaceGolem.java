package game.actors;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actions.DoNothingAction;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.weapons.Weapon;
import game.utils.Ability;
import game.utils.Status;
import game.actions.AttackAction;
import game.behaviours.FollowBehaviour;
import game.behaviours.AttackBehaviour;
import game.behaviours.WanderBehaviour;
import game.weapons.FurnaceWeapon;

import java.util.Map;
import java.util.TreeMap;

/**
 * Class representing the Furnace Golem
 *
 * @author Adrian Kristanto
 */
public class FurnaceGolem extends Actor {

    /**
     * A map of behaviours that the Furnace Golem can do
     */
    private Map<Integer, Behaviour> behaviours = new TreeMap<>();

    /**
     * The first priority of the behaviours
     */
    private final int FIRST_PRIORITY = 1;

    /**
     * The second priority of the behaviours
     */
    private final int SECOND_PRIORITY = 2;

    /**
     * The third priority of the behaviours
     */
    private final int THIRD_PRIORITY = 3;

    /**
     * Constructor.
     * @param actor the actor that the Furnace Golem will stomp or follow
     */
    public FurnaceGolem(Actor actor) {
        super("Furnace Golem", 'A', 1000);
        this.behaviours.put(THIRD_PRIORITY, new WanderBehaviour());
        this.behaviours.put(SECOND_PRIORITY, new FollowBehaviour(actor));
        this.behaviours.put(FIRST_PRIORITY, new AttackBehaviour(actor));
        this.setIntrinsicWeapon(new FurnaceWeapon());
    }

    /**
     * Furnace Golem plays its turn by executing the behaviours in the order of priority
     * @param actions the list of actions that the Furnace Golem can do
     * @param lastAction the last action that the Furnace Golem did
     * @param map the map that the Furnace Golem is on
     * @param display the display that will display the map
     * @return the action that the Furnace Golem will do
     */
    @Override
    public Action playTurn(ActionList actions, Action lastAction, GameMap map, Display display) {
        for (Behaviour behaviour : behaviours.values()) {
            Action action = behaviour.getAction(this, map);
            if(action != null)
                return action;
        }
        return new DoNothingAction();
    }

    /**
     * Get the allowable actions that can be performed on the Furnace Golem
     * @param otherActor the Actor that might be performing attack
     * @param direction  String representing the direction of the other Actor
     * @param map        current GameMap
     * @return a list of allowable actions that can be performed on the Furnace Golem
     */
    @Override
    public ActionList allowableActions(Actor otherActor, String direction, GameMap map) {
        ActionList actions = new ActionList();
        if (otherActor.hasCapability(Status.HOSTILE_TO_ENEMY)) {
            actions.add(new AttackAction(this, direction));
            for (Item item : otherActor.getItemInventory()) {
                if (item.hasCapability(Ability.CAN_ATTACK)) {
                    actions.add(new AttackAction(this, direction, (Weapon) item));
                }
            }
        }
        return actions;
    }
}
