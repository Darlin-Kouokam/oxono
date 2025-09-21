package oxono.model;

import oxono.model.strategy.Strategy;

/**
 * The IAPlayer class represents an AI player in the game.
 * It extends the Player class and uses a strategy to make moves.
 */
public class IAPlayer extends Player {
    private Strategy strategy;

    /**
     * Constructs an IAPlayer instance with the specified color and strategy.
     *
     * @param color the color of the player
     * @param strategy the strategy used by the AI player
     */
    public IAPlayer(Color color, Strategy strategy) {
        super(color);
        this.strategy = strategy;
    }

    /**
     * Executes the strategy for the AI player in the given game.
     *
     * @param game the game in which the strategy is executed
     */
    public void execute(Game game) {
        strategy.execute(game);
    }
}