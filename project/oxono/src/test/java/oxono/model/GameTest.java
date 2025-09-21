package oxono.model;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class GameTest {
    private Game game;

    @BeforeEach
    public void setUp() {
        game = new Game();
        game.initialize(new GameSettings(6,PlayerStrategies.PLAYER_VS_PLAYER));
    }

    @Test
    public void testInitialGameState() {
        assertEquals(GameState.MOVE, game.getGameState());
        assertEquals(Color.PINK, game.getCurrentPlayer().getColor());
    }

    @Test
    public void testValidTotemMove() {
        game.playTotem(Symbol.X, new Position(3, 2));
        assertEquals(new Position(3, 2), game.getTotemPosition(Symbol.X));
        assertEquals(GameState.INSERT, game.getGameState());
    }

    @Test
    public void testInvalidTotemMove() {
        game.playTotem(Symbol.X, new Position(3, 2));
        assertThrows(OxonoException.class, () -> game.playTotem(Symbol.X, new Position(4, 1)));
    }

    @Test
    public void testValidPawnPlacement2() {
        game.playTotem(Symbol.X, new Position(3, 4));
        Position pawnPosition = new Position(3, 3);
        game.playPawn(pawnPosition);

        assertNotNull(game.getObjectAt(pawnPosition));
        assertTrue(game.getObjectAt(pawnPosition) instanceof Pawn);
    }


    @Test
    public void testPlayTotemHorizontalMove() {
        // Teste le déplacement horizontal du totem X
        game.playTotem(Symbol.X, new Position(3, 2));
        assertEquals(new Position(3, 2), game.getTotemPosition(Symbol.X));
    }
    @Test
    public void testCannotMoveTotemInInsertState() {
        // Passe à l'état INSERT en déplaçant un totem
        game.playTotem(Symbol.X, new Position(3, 2));

        // Tente de déplacer un autre totem dans l'état INSERT
        assertThrows(OxonoException.class, () -> game.playTotem(Symbol.O, new Position(3, 3)));
    }

    @Test
    public void testPlayPawn() {
        // Place un totem pour passer à l'état INSERT
        Position totemPosition = new Position(3, 4);
        game.playTotem(Symbol.X, totemPosition);
        assertEquals(GameState.INSERT, game.getGameState());

        // Place un pion verticalement adjacent au totem
        Position pawnPosition = new Position(3, 5);
        game.playPawn(pawnPosition);
        assertEquals(GameState.MOVE, game.getGameState());
        assertNotNull(game.getObjectAt(pawnPosition));
        assertTrue(game.getObjectAt(pawnPosition) instanceof Pawn);
    }
    @Test
    void testValidPawnPlacement() {
        // Place un totem pour permettre le placement de pion
        game.playTotem(Symbol.X, new Position(3, 4));

        // Place un pion dans une position valide adjacente au totem
        Position pawnPosition = new Position(3, 5);
        game.playPawn(pawnPosition);

        assertNotNull(game.getObjectAt(pawnPosition));
        assertTrue(game.getObjectAt(pawnPosition) instanceof Pawn);
    }

    @Test
    public void testSwitchPlayerAfterPlay() {
        // Place un totem et un pion pour vérifier le changement de joueur
        game.playTotem(Symbol.X, new Position(3, 5));
        game.playPawn(new Position(3, 4));
        assertEquals(Color.BLACK, game.getCurrentPlayer().getColor());

        // Répète l'action pour vérifier que le joueur rechange après chaque tour
        game.playTotem(Symbol.O, new Position(2, 3));
        game.playPawn(new Position(2, 2));
        assertEquals(Color.PINK, game.getCurrentPlayer().getColor());
    }

    @Test
    public void testPlayUndo() {
        game.playTotem(Symbol.X, new Position(1, 3));
        System.out.println(game.getTotemPosition(Symbol.X));
        game.playPawn(new Position(2, 3));

        game.playTotem(Symbol.X, new Position(1, 4));
        System.out.println(game.getTotemPosition(Symbol.X));
        game.playPawn(new Position(1, 5));

        game.playTotem(Symbol.X, new Position(0, 4));
        System.out.println(game.getTotemPosition(Symbol.X));
        game.playPawn(new Position(1, 4));

        game.playTotem(Symbol.X, new Position(0, 5));
        System.out.println(game.getTotemPosition(Symbol.X));
        game.playPawn(new Position(0, 4));

        game.playTotem(Symbol.O, new Position(0, 2));
        game.playPawn(new Position(1,2));

        System.out.println(game.getMovements(Symbol.X));
        System.out.println(game.getGameState());
        game.playTotem(Symbol.X, new Position(0, 3));
        System.out.println(game.getTotemPosition(Symbol.X));
        game.playUndo();
        System.out.println(game.getTotemPosition(Symbol.X));

        assertEquals(new Position(0, 5), game.getTotemPosition(Symbol.X));
        assertNull(game.getObjectAt(new Position(0, 3)));
    }
    @Test
    public void testPlayUndoAfterWin() {
        // Place a totem and a pawn to simulate a win
        game.playTotem(Symbol.X, new Position(1, 3));
        game.playUndo();

        System.out.println(game.getGameState());
        assertEquals(GameState.MOVE, game.getGameState());

    }

    @Test
    public void undoTest() {
        game.playTotem(Symbol.X, new Position(3, 5));
        game.playUndo();
        game.playTotem(Symbol.X, new Position(0, 3));
        assertInstanceOf(Totem.class, game.getObjectAt(new Position(0,3)));
    }
}
