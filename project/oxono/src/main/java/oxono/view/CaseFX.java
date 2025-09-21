package oxono.view;

import javafx.scene.layout.*;


public class CaseFX extends StackPane{

    public CaseFX(){
        this.getStyleClass().add("stack-pane");
    }

    public void setHighlight(String name) {
            this.getStyleClass().add(name);
    }
}
