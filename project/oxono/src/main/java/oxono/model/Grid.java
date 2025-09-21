package oxono.model;

import java.util.*;

/**
 * The Grid class represents the game grid and provides methods to manipulate the grid, such as moving totems and placing pawns.
 */
public class Grid {
    private Totem totemX;
    private Totem totemO;

    private Position positionX;
    private Position positionO;
    private Totem lastTotem;

    private final OxonoObject[][] grid;
    public int size;

    /**
     * Constructs a Grid instance with the specified size.
     *
     * @param size the size of the grid
     */
    public Grid(int size) {
        this.size = size;
        this.grid = new OxonoObject[size][size];
    }

    /**
     * Gets the totem associated with the specified symbol.
     *
     * @param symbol the symbol of the totem
     * @return the totem associated with the specified symbol
     */
    public Totem getTotem(Symbol symbol) {
        if (symbol == Symbol.X) {
            return totemX;
        } else {
            return totemO;
        }
    }

    /**
     * Checks if the specified position is inside the grid.
     *
     * @param position the position to check
     * @return true if the position is inside the grid, false otherwise
     */
    public boolean isInside(Position position) {
        return (position.row() >= 0 && position.col() >= 0 && position.row() < size && position.col() < size);
    }

    /**
     * Moves the specified totem to the new position.
     *
     * @param newPosition the new position to move the totem to
     * @param totem the totem to move
     * @throws OxonoException if the move is invalid
     */
    public void moveTotem(Position newPosition, Totem totem) {
        Position oldPosition = getPositionTotem(totem.getSymbol());
        if (!isValidMove(newPosition, oldPosition)) {
            throw new OxonoException("Invalid move");
        } else {
            grid[oldPosition.row()][oldPosition.col()] = null;
            grid[newPosition.row()][newPosition.col()] = totem;
            lastTotem = totem;
            if (lastTotem.getSymbol() == Symbol.X) {
                positionX = newPosition;
            } else {
                positionO = newPosition;
            }
        }
    }

    /**
     * Checks if the move to the specified position is valid.
     *
     * @param position the position to move to
     * @param totem the current position of the totem
     * @return true if the move is valid, false otherwise
     */
    public boolean isValidMove(Position position, Position totem) {
        if (!isInside(position)) {
            return false;
        }
        return getValidPlace(totem).contains(position);
    }

    /**
     * Gets the valid positions for placing a totem from the specified position.
     *
     * @param position the current position of the totem
     * @return a list of valid positions for placing the totem
     */
    public List<Position> getValidPlace(Position position) {
        if (isEncircled(position)) {
            if (checkNoEmptyPlace(position).isEmpty()) {
                return getAllEmptyPlace();
            }
            return checkNoEmptyPlace(position);
        }
        return allPositionsEmptyInRowAndCol(position);
    }

    /**
     * Places a pawn at the specified position.
     *
     * @param position the position to place the pawn at
     * @param pawn the pawn to place
     * @return the game data associated with the placement
     * @throws OxonoException if the placement is invalid
     */
    public GameData placePawn(Position position, Pawn pawn) {
        Position posTotem = getPositionTotem(pawn.getSymbol());
        if (!isValidInsert(position, posTotem, pawn)) {
            throw new OxonoException("Invalid placement");
        }
        grid[position.row()][position.col()] = pawn;

        return new GameData(OxonoEvent.INSERT)
                .addData("from", posTotem)
                .addData("to", position)
                .addData("object", pawn);
    }

    /**
     * Checks if the insertion of a pawn at the specified position is valid.
     *
     * @param position the position to insert the pawn at
     * @param posTotem the current position of the totem
     * @param pawn the pawn to insert
     * @return true if the insertion is valid, false otherwise
     * @throws OxonoException if the insertion is invalid
     */
    private boolean isValidInsert(Position position, Position posTotem, Pawn pawn) {
        if (!isInside(position) || grid[position.row()][position.col()] != null) {
            throw new OxonoException("Placement out of board");
        }
        if (isEncircled(posTotem)) {
            return true;
        }
        return getValidInsert(posTotem).contains(position);
    }

    /**
     * Gets the valid positions for inserting a pawn from the specified position.
     *
     * @param position the current position of the totem
     * @return a list of valid positions for inserting the pawn
     */
    public List<Position> getValidInsert(Position position) {
        List<Position> validPositions = new ArrayList<>();
        for (Direction dir : Direction.values()) {
            int row = position.row() + dir.getDx();
            int col = position.col() + dir.getDy();
            Position curPosition = new Position(row, col);

            if (isInside(curPosition)) {
                if (isEmpty(curPosition)) {
                    validPositions.add(curPosition);
                }
            }
        }
        return validPositions;
    }

    /**
     * Checks if the specified position is empty.
     *
     * @param position the position to check
     * @return true if the position is empty, false otherwise
     */
    public boolean isEmpty(Position position) {
        return grid[position.row()][position.col()] == null;
    }

    /**
     * Gets all empty positions in the same row and column as the specified position.
     *
     * @param position the current position of the totem
     * @return a list of empty positions in the same row and column
     */
    public List<Position> allPositionsEmptyInRowAndCol(Position position) {
        List<Position> positions = new ArrayList<>();
        for (Direction dir : Direction.values()) {
            int row = position.row();
            int col = position.col();
            Position curPosition;
            do {
                row = row + dir.getDx();
                col = col + dir.getDy();
                curPosition = new Position(row, col);
                if (isInside(curPosition) && isEmpty(curPosition)) {
                    positions.add(curPosition);
                }
            } while (isInside(curPosition) && isEmpty(curPosition));
        }
        return positions;
    }

    /**
     * Gets all empty positions on the grid.
     *
     * @return a list of all empty positions on the grid
     */
    public List<Position> getAllEmptyPlace() {
        List<Position> positions = new ArrayList<>();
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                Position p = new Position(i, j);
                if (isEmpty(p)) {
                    positions.add(p);
                }
            }
        }
        return positions;
    }

    /**
     * Checks for empty positions around the specified position.
     *
     * @param position the current position of the totem
     * @return a list of empty positions around the specified position
     */
    public List<Position> checkNoEmptyPlace(Position position) {
        List<Position> positions = new ArrayList<>();
        for (Direction dir : Direction.values()) {
            int row = position.row() + dir.getDx();
            int col = position.col() + dir.getDy();
            Position curPosition = new Position(row, col);
            Boolean bool = false;
            while (isInside(curPosition) && !bool) {
                if (isEmpty(curPosition)) {
                    positions.add(curPosition);
                    bool = true;
                }
                row += dir.getDx();
                col += dir.getDy();
                curPosition = new Position(row, col);
            }
        }
        return positions;
    }

    /**
     * Checks if the totem at the specified position is completely encircled.
     *
     * @param position the current position of the totem
     * @return true if the totem is completely encircled, false otherwise
     */
    public boolean isEncircled(Position position) {
        int[][] directions = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
        for (int[] dir : directions) {
            int x = position.row() + dir[0];
            int y = position.col() + dir[1];
            if (isInside(new Position(x, y)) && grid[x][y] == null) {
                return false;
            }
        }
        return true;
    }

    /**
     * Removes a pawn from the specified position.
     *
     * @param position the position to remove the pawn from
     */
    public void removePawn(Position position) {
        if (isInside(position) && grid[position.row()][position.col()] instanceof Pawn) {
            grid[position.row()][position.col()] = null;
        }
    }

    /**
     * Gets the object at the specified position.
     *
     * @param position the position to get the object from
     * @return the object at the specified position, or null if the position is outside the grid
     */
    public OxonoObject getObjectAt(Position position) {
        if (isInside(position)) {
            return grid[position.row()][position.col()];
        }
        return null;
    }

    /**
     * Gets the position of the totem with the specified symbol.
     *
     * @param symbol the symbol of the totem
     * @return the position of the totem
     */
    public Position getPositionTotem(Symbol symbol) {
        return symbol == Symbol.X ? positionX : positionO;
    }

    /**
     * Checks if there is a winning condition at the specified position.
     *
     * @param pawnPosition the position of the last placed pawn
     * @return true if there is a winning condition, false otherwise
     * @throws OxonoException if the position is not a pawn
     */
    public boolean checkWin(Position pawnPosition) {
        if (!isInside(pawnPosition)) {
            throw new OxonoException("pawnPosition is not a Pawn");
        }
        return checkLine(pawnPosition);
    }

    /**
     * Checks if there is a winning line at the specified position.
     *
     * @param pawnPosition the position of the last placed pawn
     * @return true if there is a winning line, false otherwise
     */
    public boolean checkLine(Position pawnPosition) {
        int countLineByColorVertical = countAlignment(Direction.UP, pawnPosition, false) + countAlignment(Direction.DOWN, pawnPosition, false);
        int countLineBySymbolVertical = countAlignment(Direction.UP, pawnPosition, true) + countAlignment(Direction.DOWN, pawnPosition, true);
        int countLineBySymbolHorizontal = countAlignment(Direction.RIGHT, pawnPosition, true) + countAlignment(Direction.LEFT, pawnPosition, true);
        int countLineByColor = countAlignment(Direction.LEFT, pawnPosition, false) + countAlignment(Direction.RIGHT, pawnPosition, false);
        return countLineBySymbolHorizontal > 4 || countLineBySymbolVertical > 4 || countLineByColor > 4 || countLineByColorVertical > 4;
    }

    /**
     * Counts the number of aligned pawns in the specified direction.
     *
     * @param dir the direction to check
     * @param pawnPosition the position of the last placed pawn
     * @param filterBySymbol true to filter by symbol, false to filter by color
     * @return the number of aligned pawns
     */
    public int countAlignment(Direction dir, Position pawnPosition, boolean filterBySymbol) {
        int count = 1;
        Position currentPos = new Position(pawnPosition.row() + dir.getDx(), pawnPosition.col() + dir.getDy());
        if (!(getObjectAt(pawnPosition) instanceof Pawn)) {
            return count;
        }
        Pawn reference = ((Pawn) getObjectAt(pawnPosition));
        int pawnIndex = 1;
        while (isInside(currentPos) && (pawnIndex < 4)) {
            OxonoObject currentObject = getObjectAt(currentPos);
            if (!(currentObject instanceof Pawn)) {
                return count;
            }
            Pawn currentPawn = (Pawn) currentObject;
            if ((filterBySymbol && currentPawn.getSymbol() == reference.getSymbol()) ||
                    (!filterBySymbol && currentPawn.getColor() == reference.getColor())) {
                count++;
            } else {
                return count;
            }
            currentPos = new Position(currentPos.row() + dir.getDx(), currentPos.col() + dir.getDy());
            pawnIndex++;
        }
        return count;
    }

    /**
     * Places a pawn at the specified position for testing purposes.
     *
     * @param position the position to place the pawn at
     * @param pawn the pawn to place
     */
    void placePawnTest(Position position, Pawn pawn) {
        if (isInside(position)) {
            grid[position.row()][position.col()] = pawn;
        }
    }

    /**
     * Moves a totem to the specified position for testing purposes.
     *
     * @param position the new position to move the totem to
     * @param totem the totem to move
     * @param oldPosition the old position of the totem
     */
    public void moveTotemTest(Position position, Totem totem, Position oldPosition) {
        if (isInside(position)) {
            grid[position.row()][position.col()] = totem;
            if (totem.getSymbol() == Symbol.X) {
                positionX = position;
            } else {
                positionO = position;
            }
            grid[oldPosition.row()][oldPosition.col()] = null;
        }
    }

    /**
     * Sets a piece at the specified position on the grid.
     *
     * @param object the piece to set
     * @param position the position to set the piece at
     */
    public void setPiece(OxonoObject object, Position position) {
        if (object instanceof Totem totem) {
            if (totem.getSymbol() == Symbol.X) {
                positionX = position;
                totemX = (Totem) object;
            } else {
                positionO = position;
                totemO = (Totem) object;
            }
        }
        grid[position.row()][position.col()] = object;
    }

    /**
     * Clears the piece at the specified position on the grid.
     *
     * @param position the position to clear
     */
    public void clear(Position position) {
        grid[position.row()][position.col()] = null;
    }

    /**
     * The Direction enum represents the possible directions for movement on the grid.
     */
    private enum Direction {
        UP(0, -1),
        DOWN(0, 1),
        LEFT(-1, 0),
        RIGHT(1, 0);

        private int dx, dy;

        /**
         * Constructs a Direction instance with the specified deltas.
         *
         * @param dx the delta for the x-coordinate
         * @param dy the delta for the y-coordinate
         */
        Direction(int dx, int dy) {
            this.dx = dx;
            this.dy = dy;
        }

        /**
         * Gets the delta for the x-coordinate.
         *
         * @return the delta for the x-coordinate
         */
        public int getDx() {
            return dx;
        }

        /**
         * Gets the delta for the y-coordinate.
         *
         * @return the delta for the y-coordinate
         */
        public int getDy() {
            return dy;
        }
    }
}