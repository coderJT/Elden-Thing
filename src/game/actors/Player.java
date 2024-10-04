package game.actors;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttribute;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.displays.Menu;
import game.utils.Ability;
import game.utils.FancyMessage;
import game.utils.PlayerAttributes;
import game.utils.Status;
import game.weapons.BareFist;


/**
 * Class representing the Player.
 * Created by:
 * @author Adrian Kristanto
 * Modified by:
 * Tan Wei Liang
 */
public class Player extends Actor {

    /**
     * Constructor.
     *
     * @param name        Name to call the player in the UI
     * @param displayChar Character to represent the player in the UI
     * @param hitPoints   Player's starting number of hitpoints
     * @param mana        Player's starting number of mana
     * @param strength    Player's starting strength
     */
    public Player(String name, char displayChar, int hitPoints, int mana, int strength) {
        super(name, displayChar, hitPoints);
        this.addCapability(Status.HOSTILE_TO_ENEMY);
        this.addCapability(Ability.CAN_ENTER_FLOOR);
        this.addCapability(Ability.BURNABLE);
        this.addCapability(Ability.CAN_ENTER_MAPS);
        this.addCapability(Ability.CAN_BE_POISONED);
        this.setIntrinsicWeapon(new BareFist());
        this.addAttribute(BaseActorAttributes.MANA, new BaseActorAttribute(mana));
        this.addAttribute(PlayerAttributes.STRENGTH, new BaseActorAttribute(strength));
    }

    /**
     * The method to be called when the player falls unconscious.
     * @param actor The perpetrator
     * @param map   The map where the actor fell unconscious
     * @return     The message to be displayed when the player falls unconscious
     */
    @Override
    public String unconscious(Actor actor, GameMap map){
        map.removeActor(this);
        return FancyMessage.YOU_DIED;
    }

    /**
     * The method that illustrates the player's turn of play.
     * @param actions    collection of possible Actions for this Actor
     * @param lastAction The Action this Actor took last turn.
     * @param map        the map containing the Actor
     * @param display    the I/O object to which messages may be written
     * @return the Action that the player will do
     */
    @Override
    public Action playTurn(ActionList actions, Action lastAction, GameMap map, Display display) {
        if (!(this.isConscious())) {
            this.unconscious(map);
        }

        // Handle multi-turn Actions
        if (lastAction.getNextAction() != null)
            return lastAction.getNextAction();

        // return/print the console menu
        Menu menu = new Menu(actions);

        return menu.showMenu(this, display);
    }

    /**
     * Displays extra attributes that the player has
     * @return display for player
     */
    @Override
    public String toString() {
        return super.toString() + " | Mana : (" +
                this.getAttribute(BaseActorAttributes.MANA) + "/" +
                this.getAttributeMaximum(BaseActorAttributes.MANA) + ") | Strength : (" +
                this.getAttribute(PlayerAttributes.STRENGTH) + "/" +
                this.getAttributeMaximum(PlayerAttributes.STRENGTH) + ")";
    }
}
