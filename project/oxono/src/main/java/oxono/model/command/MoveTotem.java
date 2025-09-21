package oxono.model.command;

import oxono.model.*;

/**
 * The MoveTotem class implements the Command interface to move a totem on the grid.
 * It stores the old and new positions of the totem, the grid, and the player performing the move.
 */
public class MoveTotem implements Command {

    private Position oldPosition;
    private Totem totem;
    private Position newPosition;
    private Grid grid;
    private Player player;

    /**
     * Constructs a MoveTotem command with the specified totem, new position, grid, player, and old position.
     *
     * @param totem the totem to be moved
     * @param newPosition the new position of the totem
     * @param grid the grid on which the totem is moved
     * @param player the player performing the move
     * @param oldPosition the old position of the totem
     */
    public MoveTotem(Totem totem, Position newPosition, Grid grid, Player player, Position oldPosition) {
        this.oldPosition = oldPosition;
        this.totem = totem;
        this.newPosition = newPosition;
        this.grid = grid;
        this.player = player;
    }

    /**
     * Returns the old position of the totem.
     *
     * @return the old position of the totem
     */
    public Position getOldPosition() {
        return oldPosition;
    }

    /**
     * Returns the totem being moved.
     *
     * @return the totem being moved
     */
    public Totem getTotem() {
        return totem;
    }

    /**
     * Returns the new position of the totem.
     *
     * @return the new position of the totem
     */
    public Position getNewPosition() {
        return newPosition;
    }

    /**
     * Executes the move by setting the totem at the new position and clearing the old position on the grid.
     */
    @Override
    public void execute() {
        grid.setPiece(totem, newPosition);
        grid.clear(oldPosition);
    }

    /**
     * Reverses the move by clearing the new position and setting the totem back at the old position on the grid.
     */
    @Override
    public void unexecute() {
        grid.clear(newPosition);
        grid.setPiece(totem, oldPosition);
    }
}