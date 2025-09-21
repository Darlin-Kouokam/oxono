package oxono.model;

import java.util.Stack;

/**
 * The Player class represents a player in the Oxono game.
 * Each player has a color and two stacks of pawns (O and X).
 */
public class Player {
    private Color color;
    private Stack<Pawn> stackO;
    private Stack<Pawn> stackX;

    /**
     * Constructs a Player instance with the specified color.
     *
     * @param color the color of the player
     */
    public Player(Color color) {
        this.color = color;
        this.stackX = new Stack<>();
        this.stackO = new Stack<>();
        initializePawns();
    }

    /**
     * Initializes the pawns for the player.
     * Each player starts with 8 pawns of each symbol (O and X).
     */
    private void initializePawns() {
        for (int i = 0; i < 8; i++) {
            stackO.push(new Pawn(Symbol.O, this.color));
            stackX.push(new Pawn(Symbol.X, this.color));
        }
    }

    /**
     * Gets the color of the player.
     *
     * @return the color of the player
     */
    public Color getColor() {
        return this.color;
    }

    /**
     * Checks if the player has any pawns of the specified symbol.
     *
     * @param symbol the symbol of the pawn (O or X)
     * @return true if the player has at least one pawn of the specified symbol, false otherwise
     */
    public boolean hasPawn(Symbol symbol) {
        if (symbol == Symbol.O) {
            return !stackO.isEmpty();
        }
        return !stackX.isEmpty();
    }

    /**
     * Uses a pawn of the specified symbol.
     * Removes a pawn from the stack of the specified symbol.
     *
     * @param symbol the symbol of the pawn (O or X)
     */
    public void usePawn(Symbol symbol) {
        if (symbol == Symbol.O) {
            stackO.pop();
        } else {
            stackX.pop();
        }
    }

    /**
     * Adds a pawn of the specified symbol to the player's stack.
     *
     * @param symbol the symbol of the pawn (O or X)
     */
    public void addPawn(Symbol symbol) {
        if (symbol == Symbol.O) {
            stackO.push(new Pawn(Symbol.O, this.color));
        } else {
            stackX.push(new Pawn(Symbol.X, this.color));
        }
    }

    /**
     * Gets the number of remaining pawns of the specified symbol.
     *
     * @param symbol the symbol of the pawn (O or X)
     * @return the number of remaining pawns of the specified symbol
     */
    public int getRemainingPawn(Symbol symbol) {
        if (symbol == Symbol.O) {
            return stackO.size();
        }
        return stackX.size();
    }

    /**
     * Gets the total number of pawns the player has.
     *
     * @return the total number of pawns
     */
    public int getPawnCount() {
        return stackO.size() + stackX.size();
    }

    /**
     * Returns a string representation of the player.
     *
     * @return a string representation of the player
     */
    @Override
    public String toString() {
        return "Player{" +
                "color=" + color +
                '}';
    }
}