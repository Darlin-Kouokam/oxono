package oxono.view;

import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Rectangle;
import oxono.model.Color;
import oxono.model.Symbol;

public class PawnFX extends Rectangle {

    private Symbol symbol;
    private Color color;

    public PawnFX(Color color, Symbol symbol) {
        this.symbol = symbol;
        this.color = color;

        setHeight(68);
        setWidth(68);

        switch (color) {
            case PINK -> setFill(new ImagePattern(symbol == Symbol.X ? ImageFX.PawnPinkX : ImageFX.PawnPinkO));
            case BLACK -> setFill(new ImagePattern(symbol == Symbol.X ? ImageFX.PawnBlackX : ImageFX.PawnBlackO));
        }
    }

    public Symbol getSymbol() {
        return symbol;
    }

    public Color getColor() {
        return color;
    }
}
