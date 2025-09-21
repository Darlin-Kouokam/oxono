package oxono.model.observer;

import oxono.model.Game;
import oxono.model.GameData;

/**
 * The Observer interface should be implemented by any class that wants to receive updates from an Observable.
 * It provides a method to update the observer with the latest game state and event data.
 */
public interface Observer {

    /**
     * Updates the observer with the latest game state and event data.
     *
     * @param game the current state of the game
     * @param event the event data associated with the update
     */
    void update(Game game, GameData event);
}