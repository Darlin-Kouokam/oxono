package oxono.model;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class GridTest {

    private Grid grid;

    @BeforeEach
    public void setUp() {
        grid = new Grid(6);
    }


    @Test
    public void PlacePawnOutOfGridTest() {
        Pawn pawn = new Pawn(Symbol.O, Color.BLACK);
        assertThrows(OxonoException.class, () -> grid.placePawn(new Position(-1, 0), pawn));
        assertThrows(OxonoException.class, () -> grid.placePawn(new Position(6, 6), pawn));
    }

    @Test
    public void CheckWinTest() {
        Pawn pawn = new Pawn(Symbol.X, Color.BLACK);
        grid.placePawnTest(new Position(1, 0), pawn);
        grid.placePawnTest(new Position(1, 3), pawn);
        grid.placePawnTest(new Position(1, 2), pawn);
        grid.placePawnTest(new Position(1, 1), pawn);

        assertTrue(grid.checkWin(new Position(1, 0)));
    }
    @Test
    public void CheckWinTest2() {
        Pawn pawn = new Pawn(Symbol.X, Color.BLACK);
        grid.placePawnTest(new Position(1, 0), pawn);
        Totem totem = new Totem(Symbol.X);
        grid.moveTotemTest(new Position(1, 3), totem, new Position(2,2));
        grid.placePawnTest(new Position(1, 2), pawn);
        grid.placePawnTest(new Position(1, 1), pawn);

        assertFalse(grid.checkWin(new Position(1, 0)));
    }
    @Test
    void CheckWin5PawnTest() {
        Pawn pawnB = new Pawn(Symbol.X, Color.BLACK);
        Pawn pawnP = new Pawn(Symbol.X, Color.PINK);
        grid.placePawnTest(new Position(1, 0), pawnP);
        grid.placePawnTest(new Position(1, 3), pawnP);
        grid.placePawnTest(new Position(1, 2), pawnB);
        grid.placePawnTest(new Position(1, 1), pawnP);
        grid.placePawnTest(new Position(1, 4), pawnP);

        assertTrue(grid.checkWin(new Position(1, 0)));
    }
    @Test
    void CheckWinVerticalTest() {
        Pawn pawnB = new Pawn(Symbol.X, Color.BLACK);
        grid.placePawnTest(new Position(1, 0), pawnB);
        grid.placePawnTest(new Position(2, 0), pawnB);
        grid.placePawnTest(new Position(4, 0), pawnB);
        grid.placePawnTest(new Position(3, 0), pawnB);

        assertTrue(grid.checkWin(new Position(3, 0)));
    }
    @Test
    void testCheckWin_VerticalColorAlignment() {
        Grid grid = new Grid(6);

        // Préparation : placer des pions de même couleur verticalement
        Pawn pawn1 = new Pawn(Symbol.X, Color.BLACK);
        Pawn pawn2 = new Pawn(Symbol.O, Color.BLACK);
        Pawn pawn3 = new Pawn(Symbol.X, Color.BLACK);
        Pawn pawn4 = new Pawn(Symbol.O, Color.BLACK);

        grid.placePawnTest(new Position(2, 2), pawn1);
        grid.placePawnTest(new Position(3, 2), pawn2);
        grid.placePawnTest(new Position(4, 2), pawn3);
        grid.placePawnTest(new Position(5, 2), pawn4);

        assertTrue(grid.checkWin(new Position(2, 2)));
    }

    @Test
    void testCheckWin_NoAlignment() {
        Grid grid = new Grid(6);

        // Préparation : placer des pions sans alignement
        Pawn pawn1 = new Pawn(Symbol.X, Color.BLACK);
        Pawn pawn2 = new Pawn(Symbol.O, Color.PINK);
        Pawn pawn3 = new Pawn(Symbol.X, Color.PINK);
        Pawn pawn4 = new Pawn(Symbol.O, Color.BLACK);

        grid.placePawnTest(new Position(2, 2), pawn1);
        grid.placePawnTest(new Position(3, 3), pawn2);
        grid.placePawnTest(new Position(4, 4), pawn3);
        grid.placePawnTest(new Position(5, 5), pawn4);

        assertFalse(grid.checkWin(new Position(2, 2)));
    }

    @Test
    void testCheckWin_TotemBlockingAlignment() {
        Grid grid = new Grid(6);

        // Préparation : placer des pions avec un totem bloquant
        Pawn pawn1 = new Pawn(Symbol.X, Color.PINK);
        Pawn pawn2 = new Pawn(Symbol.X, Color.BLACK);
        Totem totem = new Totem(Symbol.O);
        Pawn pawn3 = new Pawn(Symbol.X, Color.BLACK);
        Pawn pawn4 = new Pawn(Symbol.X, Color.BLACK);

        grid.placePawnTest(new Position(2, 2), pawn1);
        grid.placePawnTest(new Position(2, 3), pawn2);
        grid.moveTotemTest(new Position(2, 4), totem, new Position(2,2));  // Totem bloque l'alignement
        grid.placePawnTest(new Position(2, 5), pawn3);
        grid.placePawnTest(new Position(2, 6), pawn4);

        assertFalse(grid.checkWin(new Position(2, 2)));
    }

    @Test
    void testCheckWin_MultipleTotemScenario() {
        Grid grid = new Grid(6);

        // Scénario avec plusieurs totems et alignements complexes
        Pawn pawn1 = new Pawn(Symbol.X, Color.PINK);
        Pawn pawn2 = new Pawn(Symbol.X, Color.BLACK);
        Totem totem1 = new Totem(Symbol.O);
        Totem totem2 = new Totem(Symbol.X);
        Pawn pawn3 = new Pawn(Symbol.X, Color.PINK);
        Pawn pawn4 = new Pawn(Symbol.X, Color.BLACK);

        grid.placePawnTest(new Position(2, 2), pawn1);
        grid.placePawnTest(new Position(2, 3), pawn2);
        grid.moveTotemTest(new Position(2, 4), totem1, new Position(2,2));  // Totem différent
        grid.placePawnTest(new Position(2, 5), pawn3);
        grid.moveTotemTest(new Position(2, 6), totem2, new Position(2,2));  // Autre totem
        grid.placePawnTest(new Position(2, 7), pawn4);

        assertFalse(grid.checkWin(new Position(2, 2)));
    }
        @Test
    public void removePawntest() {
        Pawn pawn = new Pawn(Symbol.X, Color.BLACK);
        grid.placePawnTest(new Position(0, 2), pawn);
        grid.removePawn(new Position(0, 2));
        assertNull(grid.getObjectAt(new Position(0, 2)));
    }

}
