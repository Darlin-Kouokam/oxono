package oxono;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;
import oxono.controller.ControllerFX;
import oxono.model.Game;
import oxono.view.ViewFX;

public class AppFX extends Application {
    public static void main(String[] args) {
        launch(AppFX.class, args);
    }

    @Override
    public void start(Stage primaryStage) {
        Game game = new Game();
        ViewFX view = new ViewFX();
        ControllerFX controller = new ControllerFX(view, game);


        Scene mainScene = new Scene(view, 800, 600);
        mainScene.getStylesheets().add(getClass().getResource("/styles.css").toExternalForm());

        primaryStage.setTitle("Oxono Board");
        primaryStage.setScene(mainScene);
        primaryStage.show();
    }
}
