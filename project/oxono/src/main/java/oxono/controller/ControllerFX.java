package oxono.controller;

import oxono.model.*;
import oxono.model.observer.Observer;
import oxono.view.StartDialogFX;
import oxono.view.ViewFX;

import java.util.List;

public class ControllerFX implements Observer {

    private Game game;
    private ViewFX viewFx;
    private Symbol lastSelectedSymbol;
    private List<Position> possibleMovements;
    private List<Position> possiblePlacements;

    public ControllerFX(ViewFX viewfx, Game game) {
        this.viewFx = viewfx;
        this.game = game;
        this.possibleMovements = List.of();
        this.possiblePlacements = List.of();
        game.registerObserver(this);
        initializeGame();
        setupEventHandlers();
        viewFx.setController(this);
        lastSelectedSymbol = game.getLastSymbol();
    }

    public void initializeGame() {
        StartDialogFX dialog = new StartDialogFX();
        dialog.showAndWait().ifPresentOrElse(
                settings -> {
                    this.game.initialize(settings);
                    if (settings.getStrategies() == PlayerStrategies.PLAYER_VS_PLAYER) {
                        viewFx.disableIaButton(true);
                    }
                    viewFx.updatePawnStacks(game);
                },
                () -> System.exit(0)
        );
    }

    public void setupEventHandlers() {
        viewFx.getUndoButton().setOnAction(e -> handleUndo());
        viewFx.getRedoButton().setOnAction(e -> handleRedo());
        viewFx.getQuitButton().setOnAction(e -> handleQuit());
        viewFx.getGiveUp().setOnAction(e -> handleGiveUp());
        viewFx.getPlayIA().setOnAction(e -> handlePlayIA());
        viewFx.updateCurrentPlayer(game.getCurrentPlayer().getColor());
        viewFx.updateGameState(game.getGameState());
    }

    private void handleGiveUp() {
        game.setGameState(GameState.GAME_OVER);
        viewFx.updateGameState(game.getGameState());
        Color color = game.getCurrentPlayer().getColor();
        if (color == Color.PINK) {
            viewFx.displayWinner(Color.BLACK);
        } else {
            viewFx.displayWinner(Color.PINK);
        }
    }

    private void handlePlayIA() {
        game.playTurn();
    }

    public void handleGridClick(int x, int y) {
        try {
            if (game.isIaturn()) {
                return;
            }
            Position clickedPosition = new Position(x, y);
            OxonoObject clickedObject = game.getObjectAt(clickedPosition);

            if (clickedObject instanceof Totem totem) {
                Symbol symbol = totem.getSymbol();
                if (game.canMoveTotem(symbol)) {
                    clearPositions();
                    lastSelectedSymbol = symbol;
                    possibleMovements = game.getMovements(symbol);
                    viewFx.colorPositions(possibleMovements, "highlightMovements");
                    viewFx.updateGameState(game.getGameState());
                }
            } else if (lastSelectedSymbol != null && game.getGameState() == GameState.MOVE) {
                game.playTotem(lastSelectedSymbol, clickedPosition);
                clearPositions();
                possiblePlacements = game.getPlacements(lastSelectedSymbol);
                viewFx.colorPositions(possiblePlacements, "highlightPlacements");
                viewFx.updateGameState(game.getGameState());
            } else if (game.getGameState() == GameState.INSERT && game.getPlacements(lastSelectedSymbol).contains(clickedPosition)) {
                game.playPawn(clickedPosition);
                viewFx.clearPositionColors(possiblePlacements, "highlightPlacements");
                lastSelectedSymbol = null;
                viewFx.updateCurrentPlayer(game.getCurrentPlayer().getColor());
                viewFx.updateGameState(game.getGameState());
            }
        } catch (OxonoException e) {
            viewFx.displayMessage(e.getMessage());
        }
    }

    private void handleUndo() {
        game.playUndo();
        clearPositions();
        lastSelectedSymbol = null;
    }

    private void handleRedo() {
        game.playRedo();
        clearPositions();
        lastSelectedSymbol = null;
    }

    private void clearPositions() {
        viewFx.clearPositionColors(possibleMovements, "highlightMovements");
        viewFx.clearPositionColors(possiblePlacements, "highlightPlacements");
    }

    private void handleQuit() {
        viewFx.quitMessage();
    }

    private void handleWinner(GameData event) {
        Color color = event.getData("color");
        viewFx.displayWinner(color);
    }

    private void handleDraw() {
        viewFx.displayDraw("Nice Try ! Let's try again");
    }

    private void handleInsert(GameData event) {
        Position insertPos = event.getData("insertPos");
        Pawn pawn = event.getData("pawn");

        viewFx.updatePawnStacks(game);
        viewFx.updatePlacePawn(insertPos, pawn);
    }

    private void handleMove(GameData event) {
        Position from = event.getData("from");
        Position to = event.getData("to");
        Totem totem = event.getData("totem");

        viewFx.updateMoveTotem(from, to, totem);
    }

    private void handleGameStart(GameData event) {
        Position totemX = event.getData("positionX");
        Position totemO = event.getData("positionO");

        viewFx.initializeGridFX(game.getSize());
        viewFx.startingGame(totemX, totemO);
        viewFx.updatePawnStacks(game);
        lastSelectedSymbol = game.getLastSymbol();
        clearPositions();
    }

    private void handleUndoMove(GameData event) {
        Position from = event.getData("from");
        Position to = event.getData("to");
        Totem totem = event.getData("totem");

        viewFx.updateMoveTotem(to, from, totem);
    }

    private void handleUndoInsert(GameData event) {
        Position to = event.getData("to");
        Pawn pawn = event.getData("pawn");

        viewFx.resetPlacePawn(to);
        viewFx.updatePawnStacks(game);
    }

    private void handleRedoMove(GameData event) {
        Position from = event.getData("from");
        Position to = event.getData("to");
        Totem totem = event.getData("totem");

        viewFx.updateMoveTotem(from, to, totem);
    }

    private void handleRedoInsert(GameData event) {
        Position from = event.getData("from");
        Pawn pawn = event.getData("pawn");

        viewFx.updatePlacePawn(from, pawn);
        viewFx.updatePawnStacks(game);
    }

    @Override
    public void update(Game game, GameData event) {
        switch (event.getEvent()) {
            case GAME_START -> handleGameStart(event);
            case INSERT -> handleInsert(event);
            case MOVE -> handleMove(event);
            case UNDO_MOVE -> handleUndoMove(event);
            case UNDO_INSERT -> handleUndoInsert(event);
            case REDO_MOVE -> handleRedoMove(event);
            case REDO_INSERT -> handleRedoInsert(event);
            case GAME_OVER -> handleWinner(event);
            case DRAW -> handleDraw();
            default -> throw new IllegalStateException("Unknown event: " + event.getEvent());
        }
    }

}