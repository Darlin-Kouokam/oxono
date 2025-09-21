package oxono.model.strategy;

import oxono.model.Game;

/**
 * The Strategy interface should be implemented by any class that defines a strategy for the game.
 * It provides a method to execute the strategy using the provided game instance.
 */
public interface Strategy {

    /**
     * Executes the strategy using the provided game instance.
     *
     * @param game the game instance on which the strategy is executed
     */
    void execute(Game game);
}