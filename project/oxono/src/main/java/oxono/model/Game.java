package oxono.model;

import oxono.model.command.Command;
import oxono.model.command.CommandManager;
import oxono.model.command.MoveTotem;
import oxono.model.command.PlacePawn;
import oxono.model.observer.Observable;
import oxono.model.observer.Observer;
import oxono.model.strategy.RandomStrategy;
import oxono.model.strategy.Strategy;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/**
 * The Game class represents the main game logic and state management for the Oxono game.
 * It implements the Observable interface to allow observers to be notified of game state changes.
 */
public class Game implements Observable {
    private Grid grid;
    private Player player1;
    private Player player2;
    private Player currentPlayer;
    private GameState gameState;
    private List<Observer> observers;
    private int size;
    private CommandManager commandManager;
    private Symbol lastSymbol;
    private boolean iaturn;

    /**
     * Constructs a new Game instance with initial settings.
     */
    public Game() {
        gameState = GameState.MOVE;
        observers = new ArrayList<>();
        commandManager = new CommandManager();
        if (checkIsIA()) {
            iaturn = false;
        }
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
     * Sets the players for the game.
     *
     * @param player1 the first player
     * @param player2 the second player
     */
    public void setPlayers(Player player1, Player player2) {
        this.player1 = player1;
        this.player2 = player2;
    }

    /**
     * Gets the object at the specified position on the grid.
     *
     * @param position the position on the grid
     * @return the object at the specified position
     */
    public OxonoObject getObjectAt(Position position) {
        return grid.getObjectAt(position);
    }

    /**
     * Gets the last symbol used in the game.
     *
     * @return the last symbol used
     */
    public Symbol getLastSymbol() {
        return lastSymbol;
    }

    /**
     * Checks if the second player is an AI player.
     *
     * @return true if the second player is an AI player, false otherwise
     */
    public boolean checkIsIA() {
        return player2 instanceof IAPlayer;
    }

    /**
     * Checks if it is the AI player's turn.
     *
     * @return true if it is the AI player's turn, false otherwise
     */
    public boolean isIaturn() {
        if (checkIsIA()) {
            return iaturn;
        }
        return false;
    }

    /**
     * Initializes the game with the specified settings.
     *
     * @param settings the game settings
     */
    public void initialize(GameSettings settings) {
        this.size = settings.getSize();
        this.grid = new Grid(this.size);

        int middleX = size / 2;
        int middleO = (size / 2) - 1;

        Totem totemX = new Totem(Symbol.X);
        Totem totemO = new Totem(Symbol.O);
        Position positionX = new Position(middleX, middleX);
        Position positionO = new Position(middleO, middleO);
        boolean isIA = checkIsIA();

        grid.setPiece(totemX, positionX);
        grid.setPiece(totemO, positionO);

        gameState = GameState.MOVE;

        initializePlayers(settings.getStrategies());

        GameData gameData = new GameData(OxonoEvent.GAME_START)
                .addData("totemX", totemX)
                .addData("totemO", totemO)
                .addData("positionX", positionX)
                .addData("positionO", positionO)
                .addData("currentPlayer", currentPlayer)
                .addData("gameState", gameState)
                .addData("isIA", isIA);

        notifyObservers(gameData);
    }

    /**
     * Initializes the players with the specified strategies.
     *
     * @param strategies the player strategies
     */
    private void initializePlayers(PlayerStrategies strategies) {
        Strategy strategy2 = switch (strategies) {
            case PLAYER_VS_PLAYER -> null;
            case PLAYER_VS_RANDOM -> new RandomStrategy(this);
        };
        Player player2;
        if (strategies == PlayerStrategies.PLAYER_VS_PLAYER) {
            player2 = new Player(Color.BLACK);
        } else {
            player2 = new IAPlayer(Color.BLACK, strategy2);
        }
        player1 = new Player(Color.PINK);
        setPlayers(player1, player2);
        currentPlayer = player1;
    }

    /**
     * Checks if the current player can move the totem with the specified symbol.
     *
     * @param symbol the symbol of the totem
     * @return true if the totem can be moved, false otherwise
     */
    public boolean canMoveTotem(Symbol symbol) {
        return gameState == GameState.MOVE && currentPlayer.hasPawn(symbol);
    }

    /**
     * Checks if the current player can place a pawn with the specified symbol.
     *
     * @param symbol the symbol of the pawn
     * @return true if the pawn can be placed, false otherwise
     */
    public boolean canPlacePawn(Symbol symbol) {
        return gameState == GameState.INSERT && currentPlayer.hasPawn(symbol);
    }

    /**
     * Moves the totem with the specified symbol to the specified position.
     *
     * @param symbol the symbol of the totem
     * @param position the position to move the totem to
     */
    public void playTotem(Symbol symbol, Position position) {
        if (canMoveTotem(symbol)) {
            if (currentPlayer.hasPawn(symbol)) {
                Position oldPosition = getTotemPosition(symbol);
                grid.moveTotem(position, grid.getTotem(symbol));
                commandManager.doCommand(new MoveTotem(grid.getTotem(symbol), position, grid, currentPlayer, oldPosition));
                gameState = GameState.INSERT;
                lastSymbol = symbol;
                notifyObservers(new GameData(OxonoEvent.MOVE)
                        .addData("from", oldPosition)
                        .addData("to", position)
                        .addData("totem", grid.getTotem(symbol)));
            }
        } else {
            throw new OxonoException("We need to insert a pawn first!");
        }
    }

    /**
     * Places a pawn at the specified position.
     *
     * @param position the position to place the pawn at
     */
    public void playPawn(Position position) {
        Pawn pawn = new Pawn(lastSymbol, currentPlayer.getColor());
        if (canPlacePawn(lastSymbol)) {
            if (currentPlayer.hasPawn(pawn.getSymbol())) {
                currentPlayer.usePawn(pawn.getSymbol());
                grid.placePawn(position, pawn);
                commandManager.doCommand(new PlacePawn(pawn, position, grid, currentPlayer));
                gameState = GameState.MOVE;
                notifyObservers(new GameData(OxonoEvent.INSERT)
                        .addData("insertPos", position)
                        .addData("pawn", pawn));
                if (!checkEndGame(position)) {
                    if (!(currentPlayer instanceof IAPlayer) && checkIsIA()) {
                        iaturn = true;
                    }
                    switchPlayer();
                    checkDrawSituation();
                }
            }
        } else {
            throw new OxonoException("We need to place a totem first!");
        }
    }

    /**
     * Checks if the game has ended after a move at the specified position.
     *
     * @param position the position of the last move
     * @return true if the game has ended, false otherwise
     */
    public boolean checkEndGame(Position position) {
        if (grid.checkWin(position)) {
            gameState = GameState.GAME_OVER;
            GameData gameData = new GameData(OxonoEvent.GAME_OVER)
                    .addData("gameState", gameState)
                    .addData("winner", currentPlayer);
            notifyObservers(gameData);
            return true;
        }
        return false;
    }

    /**
     * Checks if the game is in a draw situation.
     */
    public void checkDrawSituation() {
        if (player1.getPawnCount() == 0 && player2.getPawnCount() == 0) {
            gameState = GameState.DRAW;
            GameData gameData = new GameData(OxonoEvent.DRAW);
            notifyObservers(gameData);
        }
    }

    /**
     * Undoes the last move or placement.
     */
    public void playUndo() {
        Command command = commandManager.undo();
        if (command == null) return;

        OxonoEvent undoEvent = null;
        GameData gameData = null;

        if (command instanceof MoveTotem moveTotem) {
            gameState = GameState.MOVE;
            undoEvent = OxonoEvent.UNDO_MOVE;
            gameData = new GameData(undoEvent)
                    .addData("from", moveTotem.getOldPosition())
                    .addData("to", moveTotem.getNewPosition())
                    .addData("totem", moveTotem.getTotem());
        } else if (command instanceof PlacePawn placePawn) {
            gameState = GameState.INSERT;
            switchPlayer();
            undoEvent = OxonoEvent.UNDO_INSERT;
            gameData = new GameData(undoEvent)
                    .addData("to", placePawn.getPosition())
                    .addData("pawn", placePawn.getPawn())
                    .addData("currentPlayer", currentPlayer)
                    .addData("totem", getObjectAt(getTotemPosition(lastSymbol)));
        }
        notifyObservers(gameData);
    }

    /**
     * Redoes the last undone move or placement.
     */
    public void playRedo() {
        Command command = commandManager.redo();
        if (command == null) return;
        OxonoEvent redoEvent = null;
        GameData gameData = null;

        if (command instanceof MoveTotem moveTotem) {
            gameState = GameState.INSERT;
            redoEvent = OxonoEvent.REDO_MOVE;
            gameData = new GameData(redoEvent)
                    .addData("from", moveTotem.getOldPosition())
                    .addData("to", moveTotem.getNewPosition())
                    .addData("totem", moveTotem.getTotem());
        } else if (command instanceof PlacePawn placePawn) {
            currentPlayer.usePawn(placePawn.getPawn().getSymbol());
            gameState = GameState.MOVE;
            switchPlayer();
            redoEvent = OxonoEvent.REDO_INSERT;
            gameData = new GameData(redoEvent)
                    .addData("from", placePawn.getPosition())
                    .addData("pawn", placePawn.getPawn());
        }
        notifyObservers(gameData);
    }

    /**
     * Switches the current player to the other player.
     */
    private void switchPlayer() {
        currentPlayer = (currentPlayer == player1) ? player2 : player1;
    }

    /**
     * Gets the remaining pawns for both players.
     *
     * @return a list of integers representing the remaining pawns for both players
     */
    public List<Integer> getPlayersPawn() {
        List<Integer> playersPawn = new ArrayList<>();
        Symbol[] symbols = {Symbol.X, Symbol.O};
        for (Player player : Arrays.asList(player1, player2)) {
            for (Symbol symbol : symbols) {
                playersPawn.add(player.getRemainingPawn(symbol));
            }
        }
        return playersPawn;
    }

    /**
     * Gets the current game state.
     *
     * @return the current game state
     */
    public GameState getGameState() {
        return gameState;
    }

    /**
     * Sets the game state.
     *
     * @param gameState the new game state
     */
    public void setGameState(GameState gameState) {
        this.gameState = gameState;
    }

    /**
     * Gets the current player.
     *
     * @return the current player
     */
    public Player getCurrentPlayer() {
        return currentPlayer;
    }

    /**
     * Gets the valid movements for the totem with the specified symbol.
     *
     * @param symbol the symbol of the totem
     * @return a list of valid positions for the totem
     */
    public List<Position> getMovements(Symbol symbol) {
        Position position = grid.getPositionTotem(symbol);
        return Collections.unmodifiableList(grid.getValidPlace(position));
    }

    /**
     * Gets the valid placements for the pawn with the specified symbol.
     *
     * @param symbol the symbol of the pawn
     * @return a list of valid positions for the pawn
     */
    public List<Position> getPlacements(Symbol symbol) {
        if (grid.isEncircled(getTotemPosition(symbol))) {
            return Collections.unmodifiableList(grid.getAllEmptyPlace());
        }
        return Collections.unmodifiableList(grid.getValidInsert(getTotemPosition(symbol)));
    }

    /**
     * Gets the position of the totem with the specified symbol.
     *
     * @param symbol the symbol of the totem
     * @return the position of the totem
     */
    public Position getTotemPosition(Symbol symbol) {
        return grid.getPositionTotem(symbol);
    }

    /**
     * Plays the turn for the current player.
     */
    public void playTurn() {
        if (currentPlayer instanceof IAPlayer && checkIsIA()) {
            iaturn = false;
            ((IAPlayer) currentPlayer).execute(this);
        }
    }

    /**
     * Registers an observer to receive updates from this observable.
     *
     * @param observer the observer to be registered
     */
    @Override
    public void registerObserver(Observer observer) {
        observers.add(observer);
    }

    /**
     * Removes a previously registered observer so that it no longer receives updates.
     *
     * @param observer the observer to be removed
     */
    @Override
    public void removeObserver(Observer observer) {
        observers.remove(observer);
    }

    /**
     * Notifies all registered observers of a state change by passing them the provided data.
     *
     * @param data the data to be passed to the observers
     */
    @Override
    public void notifyObservers(GameData data) {
        for (Observer observer : observers) {
            observer.update(this, data);
        }
    }
}