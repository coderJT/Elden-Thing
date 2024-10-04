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
import game.actions.AttackAction;
import game.behaviours.AttackBehaviour;
import game.utils.Ability;
import game.utils.Status;

import java.util.Map;
import java.util.TreeMap;

/**
 * A class that represents an Enemy Actor.
 * Created by:
 * @author Tan Wei Liang
 */
public class Enemy extends Actor {

    /**
     * A map that stores the priority-based behaviours of the Enemy
     */
    protected Map<Integer, Behaviour> behaviours = new TreeMap<>();

    /**
     * The first priority of the behaviours
     */
    protected final int FIRST_PRIORITY = 1;

    /**
     * The second priority of the behaviours
     */
    protected final int SECOND_PRIORITY = 2;

    /**
     * The third priority of the behaviours
     */
    protected final int THIRD_PRIORITY = 3;

    /**
     * Constructor for Enemy.
     * @param name Name of the Enemy
     * @param displayChar Display character of the Enemy
     * @param hitPoints Hit points of the Enemy
     * @param target The target Actor that the Enemy is attacking
     */
    public Enemy(String name, char displayChar, int hitPoints, Actor target) {
        super(name, displayChar, hitPoints);
        this.behaviours.put(FIRST_PRIORITY, new AttackBehaviour(target));
    }

    /**
     * Get the action that the Actor will perform in its turn.
     * @param actions    collection of possible Actions for this Actor
     * @param lastAction The Action this Actor took last turn. Can do interesting things in conjunction with Action.getNextAction()
     * @param map        the map containing the Actor
     * @param display    the I/O object to which messages may be written
     * @return the Action that the Actor will perform in its turn
     */
    @Override
    public Action playTurn(ActionList actions, Action lastAction, GameMap map, Display display) {
        for (Behaviour behaviour : behaviours.values()) {
            Action action = behaviour.getAction(this, map);
            if(action != null) {
                return action;
            }
        }
        return new DoNothingAction();
    }

    /**
     * Get the allowable actions to be performed on this Actor.
     * @param otherActor the other Actor
     * @param direction the direction of the other Actor
     * @param map the GameMap containing the Actor
     * @return a collection of Actions that can be performed on this actor.
     */
    @Override
    public ActionList allowableActions(Actor otherActor, String direction, GameMap map) {
        ActionList actions = new ActionList();
        if (otherActor.hasCapability(Status.HOSTILE_TO_ENEMY)) {
            actions.add(new AttackAction(this, direction));
//            for (Item item : otherActor.getItemInventory()) {
//                if (item.hasCapability(Ability.CAN_ATTACK)) {
//                    actions.add(new AttackAction(this, direction, (Weapon) item));
//                }
//            }
        }
        return actions;
    }
}


