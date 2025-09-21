package oxono.view;

import javafx.scene.Node;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import oxono.model.*;

import java.util.List;

public class GridFX extends GridPane {

    private CaseFX[][] grid;
    private int SIZE;


    public void initializeGridFX(int SIZE) {
        this.SIZE = SIZE;
        this.grid = new CaseFX[SIZE][SIZE];
        getStyleClass().add("boardFX");
        for (int row = 0; row < SIZE; row++) {
            for (int col = 0; col < SIZE; col++) {
                int finalRow = row;
                int finalCol = col;
                CaseFX caseFX = new CaseFX();
                this.add(caseFX, col, row);
                grid[finalRow][finalCol] = caseFX;
                caseFX.setOnMouseClicked(event -> {
                    if (ViewFX.controller != null) {
                        ViewFX.controller.handleGridClick(finalRow, finalCol);
                    }
                    System.out.println("Clicked on " + new Position(finalRow, finalCol));
                });
            }
        }
    }


    public int getSize() {
        return SIZE;
    }

    private TotemFX placeTotems(Symbol symbol) {
        return new TotemFX(symbol);
    }

    private PawnFX placePawn(Symbol symbol, oxono.model.Color color) {
        return new PawnFX(color, symbol);
    }


    public void colorPositions(List<Position> positions, String name) {
        for (Position position : positions) {
            CaseFX caseFX = grid[position.row()][position.col()];
            System.out.println(caseFX);
            if (caseFX != null) {
                caseFX.setHighlight(name);
            }
        }
    }


    public void clearPositionColors(List<Position> positions, String name) {
        for (Position position : positions) {
            CaseFX caseFX = grid[position.row()][position.col()];
            if (caseFX != null) {
                caseFX.getStyleClass().removeIf(style -> style.equals(name));
            }
        }
    }

    private CaseFX getCaseFXAt(Position position) {
        for (Node node : getChildren()) {
            if (GridPane.getRowIndex(node) == position.row() &&
                    GridPane.getColumnIndex(node) == position.col()) {
                return (CaseFX) node;
            }
        }
        return null;
    }

    public void updateMoveTotemGrid(Position from, Position to, Totem totem) {
        getCaseFXAt(from).getChildren().removeLast();
        getCaseFXAt(to).getChildren().add(placeTotems(totem.getSymbol()));
    }

    public void updatePlacePawnGrid(Position to, Pawn pawn) {
        getCaseFXAt(to).getChildren().add(placePawn(pawn.getSymbol(), pawn.getColor()));
    }

    public void resetPlacePawn(Position to) {
        getCaseFXAt(to).getChildren().removeLast();
    }

    public void startingGame(Position totemX, Position totemO) {
        getCaseFXAt(totemX).getChildren().add(placeTotems(Symbol.X));
        getCaseFXAt(totemO).getChildren().add(placeTotems(Symbol.O));
    }

}