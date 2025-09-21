package oxono.view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import oxono.controller.ControllerFX;
import oxono.model.*;

import java.util.List;

public class ViewFX extends BorderPane {

    private VBox buttonsVBox;
    private VBox infoVBox;
    private PawnStacks pawnStacks;
    private GridFX gridFX;
    private BorderPane main;
    static ControllerFX controller;

    private Button undoButton;
    private Button redoButton;
    private Button quitButton;
    private Button giveUpButton;
    private Button playIA;
    private Label currentPlayerLabel;
    private Label gameStateLabel;

    public ViewFX() {
        getStyleClass().add("view-fx");

        buttonsVBox = createButtonsVBox();
        gridFX = new GridFX();
        infoVBox = createInfoVBox();
        pawnStacks = new PawnStacks();
        main = new BorderPane();
        gridFX.setAlignment(Pos.CENTER);
        main.setPadding(new Insets(0, 0, 80,0));

        ImageView logo = new ImageView(ImageFX.Logo);
        logo.setFitHeight(200);
        logo.setFitWidth(300);
        logo.setPreserveRatio(true);
        logo.getStyleClass().add("logo");

        main.setCenter(logo);
        main.setBottom(gridFX);

        buttonsVBox.getStyleClass().add("buttonsVBox");
        gridFX.getStyleClass().add("grid");
        infoVBox.getStyleClass().add("info");
        pawnStacks.getStyleClass().add("pawn-stacks");
        main.getStyleClass().add("main");

        setLeft(buttonsVBox);
        setCenter(main);
        setRight(createRighContainer(infoVBox, pawnStacks));
        setPadding(new Insets(5));
    }

    private VBox createButtonsVBox() {
        VBox vbox = new VBox(15);
        vbox.setAlignment(Pos.CENTER);
        vbox.setPadding(new Insets(10));

        undoButton = new Button("Undo");
        redoButton = new Button("Redo");
        quitButton = new Button("Quit");
        giveUpButton = new Button("Give Up");
        playIA = new Button("Play IA");

        undoButton.getStyleClass().add("button");
        redoButton.getStyleClass().add("button");
        quitButton.getStyleClass().add("button");
        giveUpButton.getStyleClass().add("button");
        playIA.getStyleClass().add("button");

        vbox.getChildren().addAll(undoButton, redoButton, quitButton, giveUpButton, playIA);
        return vbox;
    }
    private VBox createInfoVBox() {
        VBox vbox = new VBox(10);
        vbox.setAlignment(Pos.CENTER);
        vbox.setPadding(new Insets(10));

        currentPlayerLabel = new Label("Current Player :");
        gameStateLabel = new Label("Game State :");

        currentPlayerLabel.getStyleClass().add("label");
        gameStateLabel.getStyleClass().add("label");

        vbox.getChildren().addAll(currentPlayerLabel, gameStateLabel);
        return vbox;
    }

    private HBox createRighContainer(VBox vBox, PawnStacks pawnStacks) {
        HBox rightContainer = new HBox(20);
        rightContainer.setAlignment(Pos.CENTER);
        rightContainer.getChildren().addAll(vBox, pawnStacks);
        return rightContainer;
    }

    public void colorPositions(List<Position> positions, String name) {
        gridFX.colorPositions(positions, name);
    }

    public void clearPositionColors(List<Position> positions, String name) {
        gridFX.clearPositionColors(positions, name);
    }

    public Button getUndoButton() {
        return undoButton;
    }

    public Button getRedoButton() {
        return redoButton;
    }

    public Button getQuitButton() {
        return quitButton;
    }

    public Button getPlayIA() {
        return playIA;
    }

    public Button getGiveUp() {
        return giveUpButton;
    }

    public void disableIaButton(Boolean bool) {
        playIA.setDisable(bool);
    }
    public void updateCurrentPlayer(Color color) {
        currentPlayerLabel.setText("Current player: " + color);
    }
    public void updateGameState(GameState gameState) {gameStateLabel.setText("Game state: " + gameState); }

    public void updateMoveTotem(Position from, Position to, Totem totem) {
        gridFX.updateMoveTotemGrid(from, to, totem);
    }

    public void updatePlacePawn(Position to, Pawn pawn) {
        gridFX.updatePlacePawnGrid(to, pawn);
    }

    public void resetPlacePawn(Position to) {
        gridFX.resetPlacePawn(to);
    }

    public void updatePawnStacks(Game game) {
        List<Integer> pawnCounts = game.getPlayersPawn();
        (pawnStacks).initializePawnStacks(pawnCounts);
    }

    public void displayMessage(String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Message of Game");
        alert.setContentText(message);
        alert.showAndWait();
    }

    public void quitMessage() {
        System.exit(0);
    }

    public void displayWinner(Color color) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Congratulations ! : There is a Winner");
        alert.setContentText("The Winner is the Player :" + color);
        alert.showAndWait();
    }
    public void displayDraw(String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Match Nul");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    public void startingGame(Position totemX, Position totemO) {
        gridFX.startingGame(totemX,totemO);
    }

    public void initializeGridFX(int size) {
        gridFX.initializeGridFX(size);
    }

    public void setController(ControllerFX controller) {
        this.controller = controller;
    }

}
