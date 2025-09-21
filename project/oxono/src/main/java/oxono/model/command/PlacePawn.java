package oxono.model.command;

import oxono.model.*;

/**
 * The PlacePawn class implements the Command interface to place a pawn on the grid.
 * It stores the pawn, its position, the grid, and the player performing the placement.
 */
public class PlacePawn implements Command {

    private Pawn pawn;
    private Position position;
    private Grid grid;
    private Player player;

    /**
     * Constructs a PlacePawn command with the specified pawn, position, grid, and player.
     *
     * @param pawn the pawn to be placed
     * @param position the position where the pawn will be placed
     * @param grid the grid on which the pawn is placed
     * @param player the player performing the placement
     */
    public PlacePawn(Pawn pawn, Position position, Grid grid, Player player) {
        this.pawn = pawn;
        this.position = position;
        this.grid = grid;
        this.player = player;
    }

    /**
     * Returns the pawn to be placed.
     *
     * @return the pawn to be placed
     */
    public Pawn getPawn() {
        return pawn;
    }

    /**
     * Returns the position where the pawn will be placed.
     *
     * @return the position where the pawn will be placed
     */
    public Position getPosition() {
        return position;
    }

    /**
     * Executes the placement by setting the pawn at the specified position on the grid.
     */
    @Override
    public void execute() {
        grid.setPiece(pawn, position);
    }

    /**
     * Reverses the placement by clearing the position on the grid and adding the pawn back to the player's collection.
     */
    @Override
    public void unexecute() {
        player.addPawn(pawn.getSymbol());
        grid.clear(position);
    }
}