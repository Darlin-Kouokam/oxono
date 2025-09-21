package oxono.view;

import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import oxono.model.Color;
import oxono.model.Symbol;

import java.util.ArrayList;
import java.util.List;

public class PawnStacks extends VBox {
    private HBox pawnBlackHBox;
    private HBox pawnPinkHBox;

    private static VBox stackOPinkVBox;
    private static VBox stackXpinkVBox;
    private static VBox stackOBlackVBox;
    private static VBox stackXBlackBox;

    private Label blackPawnLabel;
    private Label pinkPawnLabel;

    public PawnStacks() {
        super(150);
        blackPawnLabel = new Label("Player 1's Pawns");
        pinkPawnLabel = new Label("Player 2's Pawns");

        blackPawnLabel.getStyleClass().add("pawn-stack-label");
        pinkPawnLabel.getStyleClass().add("pawn-stack-label");

        this.pawnBlackHBox = new HBox(30);
        this.pawnPinkHBox    = new HBox(30);
        this.stackOPinkVBox = new VBox(-50);
        this.stackXpinkVBox = new VBox(-50);
        this.stackOBlackVBox = new VBox(-50);
        this.stackXBlackBox = new VBox(-50);

        VBox blackPawnContainer = new VBox(10, blackPawnLabel, pawnBlackHBox);
        VBox pinkPawnContainer = new VBox(10, pinkPawnLabel, pawnPinkHBox);

        pawnBlackHBox.getChildren().addAll(stackXBlackBox, stackOBlackVBox);
        pawnPinkHBox.getChildren().addAll(stackXpinkVBox, stackOPinkVBox);

        this.getChildren().addAll(blackPawnContainer, pinkPawnContainer);
    }
    public void initializePawnStacks(List<Integer> list) {
        stackXpinkVBox.getChildren().clear();
        stackOPinkVBox.getChildren().clear();
        stackXBlackBox.getChildren().clear();
        stackOBlackVBox.getChildren().clear();

        VBox[] vboxes = {stackXpinkVBox, stackOPinkVBox, stackXBlackBox, stackOBlackVBox};
        Color[] colors = {Color.PINK, Color.PINK, Color.BLACK, Color.BLACK};
        Symbol[] symbols = {Symbol.X, Symbol.O, Symbol.X, Symbol.O};

        for (int i = 0; i < vboxes.length; i++) {
            setUpStacks(colors[i], symbols[i], list.get(i));
        }
    }

    private void setUpStacks(Color color, Symbol symbol, int quantity) {
        for (int i = 0; i < quantity; i++) {
            addPawn(symbol, color);
        }
    }

    public void addPawn(Symbol symbol, Color color) {
        PawnFX pawn = new PawnFX(color, symbol);
        switch (symbol) {
            case X:
                if (color == Color.BLACK) {
                    stackXBlackBox.getChildren().add(pawn);
                } else {
                    stackXpinkVBox.getChildren().add(pawn);
                }
                break;
            case O:
                if (color == Color.BLACK) {
                    stackOBlackVBox.getChildren().add(pawn);
                } else {
                    stackOPinkVBox.getChildren().add(pawn);
                }
                break;
        }
    }
    public void resetPawnStacks() {
        initializePawnStacks(new ArrayList<>());
    }
}
