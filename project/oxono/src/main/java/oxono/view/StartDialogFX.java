package oxono.view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import oxono.model.GameSettings;
import oxono.model.PlayerStrategies;


public class StartDialogFX extends Dialog<GameSettings> {
    private ComboBox<Integer> comboBox;
    private ChoiceBox<PlayerStrategies> playerStrategies;

    public StartDialogFX() {
        this.getDialogPane().getStylesheets().add(getClass().getResource("/dialog.css").toExternalForm());

        Text title = new Text("Choose Game Settings");
        title.setStyle("-fx-text-fill: white;");
        title.getStyleClass().add("dialog-title");

        createComboBoxSize();
        createPlayerStrategies();

        GridPane grid = createGrid();
        grid.getStyleClass().add("dialog-grid");

        VBox content = new VBox(20, title, grid);
        content.getStyleClass().add("start-dialog");
        content.setAlignment(Pos.CENTER);

        this.getDialogPane().setContent(content);
        getDialogPane().getButtonTypes().addAll(ButtonType.OK);
        this.getDialogPane().getStyleClass().add("dialog-button");
        Node okButton = this.getDialogPane().lookupButton(ButtonType.OK);
        okButton.getStyleClass().add("dialog-button");

        this.setResultConverter(buttonType -> {
            if (buttonType == ButtonType.OK) {
                return new GameSettings(comboBox.getValue(), playerStrategies.getValue());
            }
            return null;
        });
    }

    private GridPane createGrid() {
        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(20, 100, 10, 10));

        Label sizeLabel = new Label("Size of Board");
        Label strategyLabel = new Label("Player strategy");

        sizeLabel.getStyleClass().add("dialog-label");
        strategyLabel.getStyleClass().add("dialog-label");

        grid.add(sizeLabel, 0, 0);
        grid.add(comboBox, 1, 0);
        grid.add(strategyLabel, 0, 1);
        grid.add(playerStrategies, 1, 1);
        return grid;
    }

    private void createComboBoxSize() {
        comboBox = new ComboBox<>();
        comboBox.getStyleClass().add("dialog-combobox");

        for (int i = 4; i <= 10; i=i+2) {
            comboBox.getItems().add(i);
        }
        comboBox.setValue(6);
    }

    private void createPlayerStrategies() {
        playerStrategies = new ChoiceBox<>();
        playerStrategies.getStyleClass().add("dialog-choicebox");
        playerStrategies.setPrefWidth(200);
        playerStrategies.getItems().setAll(PlayerStrategies.values());
        playerStrategies.setValue(PlayerStrategies.PLAYER_VS_PLAYER);
    }
}
