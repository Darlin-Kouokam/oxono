package oxono.view;

import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Rectangle;
import oxono.model.Symbol;


public class TotemFX extends Rectangle  {


    public TotemFX(Symbol symbol) {
        if (symbol == Symbol.X) {
            setFill(new ImagePattern(ImageFX.TotemX));
            setHeight(63);
            setWidth(61);
        } else if (symbol == Symbol.O) {
            setFill(new ImagePattern(ImageFX.TotemO));
            setHeight(67);
            setWidth(67);
        }
    }


}
