package oxono.view;

import oxono.model.*;

import java.util.List;
import java.util.Scanner;

public class View {
    private Game game;
    private static final Scanner scanner = new Scanner(System.in) ;

    public View(Game game) {
        this.game = game;
    }

    public void display() {
        this.display(List.of());
    }

    public void display(List<Position> placements) {
        int size = game.getSize();
        for (int row = 0; row < size; row++) {
            System.out.println("+---".repeat(size) + "+");
            for (int col = 0; col < size; col++) {
                Position pos = new Position(row, col);
                OxonoObject piece = game.getObjectAt(pos);
                if (piece != null) {
                    if (piece instanceof Totem) {
                        System.out.print("| " + getColoredPiece(piece, Color.ANSI_CYAN) + " ");
                    } else if (piece instanceof Pawn) {
                        Pawn pawn = (Pawn) piece;
                        System.out.print("| " + getColoredPiece(piece, pawn.getColor()) + " ");
                    }
                } else if (placements.contains(pos)) {
                    System.out.print("|" + "\033[43m" + "   " + "\033[0m");
                } else {
                    System.out.print("|   ");
                }
            }
            System.out.println("|");
        }
        System.out.println("+---".repeat(size) + "+");
    }

    public void showMoves(Symbol symbol) {
        this.display(game.getMovements(symbol));
    }
    public void showPlacements(Symbol symbol) {
        this.display(game.getPlacements(symbol));
    }

    public String input(String message) {
        System.out.println(message);
        return scanner.nextLine();
    }

    public void displayMenu() {
        System.out.println("====================== WELCOME TO OXONO =========================");
        System.out.println("Game Instructions:");
        System.out.println("1. Place your totems (X or O) on the board by entering the command: X 2 3");
        System.out.println("2. Place your pawns (RX or RO) after the totem, using the command: RX 2 3");
        System.out.println("3. Special commands available:");
        System.out.println("   - restart : Restart the current game");
        System.out.println("   - undo : Undo the last move");
        System.out.println("   - redo : Redo the last undone move");
        System.out.println("   - surrender : To surrender the game");
        System.out.println("   - help : Display game guide");
        System.out.println("   - quit : Quit the game");
        System.out.println("Have fun!");
        System.out.println("======================================================================");
        System.out.println();
    }
    public void displayError(String message) {
        System.out.println("\033[31m" + message + "\033[0m");
    }

    public void displayDraw() {
        System.out.println("OH no It's a DRAW !");
    }
    private String getColoredPiece(OxonoObject piece, Color color) {
        String ansiColor = getAnsiColor(color);
        return ansiColor + piece.toString() + "\033[0m";
    }

    private String getAnsiColor(Color color) {
        switch (color) {
            case PINK:
                return "\033[35m";
            case BLACK:
                return "\033[30m";
            case ANSI_CYAN:
                return "\033[36m";
            default:
                return "";
        }
    }
}

