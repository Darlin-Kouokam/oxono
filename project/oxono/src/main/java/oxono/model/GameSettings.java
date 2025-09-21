package oxono.model;

/**
 * The GameSettings class represents the settings for the game, including the size of the game grid and the player strategies.
 */
public class GameSettings {
    private int size;
    private PlayerStrategies strategies;

    /**
     * Constructs a GameSettings instance with the specified size and player strategies.
     *
     * @param size the size of the game grid
     * @param strategies the player strategies
     */
    public GameSettings(int size, PlayerStrategies strategies) {
        setSize(size);
        this.strategies = strategies;
    }

    /**
     * Gets the size of the game grid.
     *
     * @return the size of the game grid
     */
    public int getSize() {
        return size;
    }

    /**
     * Gets the player strategies.
     *
     * @return the player strategies
     */
    public PlayerStrategies getStrategies() {
        return strategies;
    }

    /**
     * Sets the size of the game grid.
     * The size must be between 4 and 10 and even.
     *
     * @param size the size of the game grid
     * @throws OxonoException if the size is not between 4 and 10 or not even
     */
    private void setSize(int size) {
        if (size < 4 || size > 10 || size % 2 != 0) {
            throw new OxonoException("Game size must be between 4 and 10 and even");
        }
        this.size = size;
    }
}