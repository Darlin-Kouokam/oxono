package oxono.model.strategy;

import oxono.model.*;

import java.util.List;
import java.util.Random;

/**
 * The RandomStrategy class implements the Strategy interface to provide a random strategy for the game.
 * It randomly selects symbols and positions for movements and placements.
 */
public class RandomStrategy implements Strategy {
    private final Random random;
    private Game game;

    /**
     * Constructs a RandomStrategy with the specified game.
     *
     * @param game the game instance to be used by this strategy
     */
    public RandomStrategy(Game game) {
        this.random = new Random();
        this.game = game;
    }

    /**
     * Executes the random strategy by selecting random symbols and positions for movements and placements.
     *
     * @param game the game instance on which the strategy is executed
     */
    @Override
    public void execute(Game game) {
        Symbol symbol = Symbol.values()[random.nextInt(Symbol.values().length)];
        List<Position> movements = game.getMovements(symbol);

        int randomPosition = random.nextInt(movements.size());
        Position pos = movements.get(randomPosition);
        game.playTotem(symbol, pos);

        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        List<Position> placements = game.getPlacements(symbol);
        int randomPlacement = random.nextInt(placements.size());
        Position placement = placements.get(randomPlacement);
        game.playPawn(placement);
    }
}