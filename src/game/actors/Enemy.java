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

public class Enemy extends Actor {

    protected Map<Integer, Behaviour> behaviours = new TreeMap<>();

    /**
     * The first priority of the behaviours
     */
    protected final int FIRST_PRIORITY = 1;

    /**
     * The second priority of the behaviours
     */
    protected final int SECOND_PRIORITY = 2;

    protected final int THIRD_PRIORITY = 3;

        /**
        * Constructor for Enemy.
        */
        public Enemy(String name, char displayChar, int hitPoints, Actor target) {
            super(name, displayChar, hitPoints);
            this.behaviours.put(FIRST_PRIORITY, new AttackBehaviour(target));
        }

    @Override
    public Action playTurn(ActionList actions, Action lastAction, GameMap map, Display display) {
        for (Behaviour behaviour : behaviours.values()) {
            Action action = behaviour.getAction(this, map);
            if(action != null)
                return action;
        }
        return new DoNothingAction();
    }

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


