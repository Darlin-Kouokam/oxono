package oxono;

import oxono.controller.Controller;
import oxono.model.Game;
import oxono.view.View;

public class AppConsole {
    public static void main(String[] args){
        Game game = new Game();
        View view = new View(game);
        Controller controller = new Controller(view, game);
        controller.start();
    }
}
