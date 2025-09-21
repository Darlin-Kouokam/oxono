package oxono.controller;

import oxono.model.*;
import oxono.model.observer.Observer;
import oxono.view.View;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Controller implements Observer {
    private Game game;
    private View view;

    public Controller(View view, Game game) {
        this.game = game;
        this.view = view;
        game.registerObserver(this);
    }

    public void start() {
        int size = Integer.parseInt(view.input("Enter a board size :"));
        GameSettings settings = new GameSettings(size, PlayerStrategies.PLAYER_VS_PLAYER);
        view.displayMenu();
        view.display();
        game.initialize(settings);
        boolean gameRunning = true;
        while (gameRunning) {
            String command = view.input("Enter command (move|insert|end): ");
            if (!command.equals("quit")) {
                try {
                    executeCommand(command);
                } catch (Exception e) {
                    view.displayError(e.getMessage());
                }
            } else {
                gameRunning = false;
            }
        }
    }

    private void executeCommand(String command) {
        boolean matched = false;
        for (OxonoAction action : OxonoAction.values()) {
            Pattern pattern = Pattern.compile(action.getRegex());
            Matcher matcher = pattern.matcher(command);

            if (matcher.matches()) {
                matched = true;
                switch (action) {
                    case MOVE -> {
                        Symbol symbol = Symbol.valueOf(matcher.group(1));
                        int x = Integer.parseInt(matcher.group(2));
                        int y = Integer.parseInt(matcher.group(3));
                        game.playTotem(symbol, new Position(x, y));
                    }
                    case INSERT -> {
                        int x = Integer.parseInt(matcher.group(1));
                        int y = Integer.parseInt(matcher.group(2));
                        game.playPawn(new Position(x, y));
                    }
                    case HELP -> {
                        view.displayMenu();
                    }
                    case SHOW_MOVES -> {
                        Symbol symbol = Symbol.valueOf(matcher.group(1));
                        game.getMovements(symbol);
                        view.showMoves(symbol);
                    }
                    case SHOW_INSERTS -> {
                        Symbol symbol = Symbol.valueOf(matcher.group(1));
                        game.getPlacements(symbol);
                        view.showPlacements(symbol);
                    }
                    case UNDO -> {
                        game.playUndo();
                    }
                    case REDO -> {
                        game.playRedo();
                    }
                    case QUIT -> {
                        System.exit(0);
                    }
                    default -> throw new IllegalStateException("Unknow action : " + action);
                }
                break;
            }

        }

        if (!matched) {
            System.out.println("Invalid command. Enter 'help' to see the list of commands.");
        }
    }

    @Override
    public void update(Game game, GameData event) {
        switch (event.getEvent()) {
            case GAME_START, INSERT, MOVE -> view.display();
            case DRAW -> view.displayDraw();
            case HELP -> view.displayMenu();
            default -> throw new IllegalStateException("Unknow event : " + event);
        }
    }
}
