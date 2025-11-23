package com.gomoku.game;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the Game class.
 */
public class GameTest {
    
    private Game game;
    
    @BeforeEach
    void setUp() {
        game = new Game(15, 15); // Standard 15x15 board
    }
    
    @Test
    void testConstructor() {
        Game g = new Game(10, 20);
        assertNotNull(g.getBoard());
        assertEquals(10, g.getBoard().getRows());
        assertEquals(20, g.getBoard().getCols());
        assertNotNull(g.getPlayerX());
        assertNotNull(g.getPlayerO());
        assertEquals(PlayerType.HUMAN, g.getPlayerX().getType());
        assertEquals(PlayerType.COMPUTER, g.getPlayerO().getType());
        assertEquals('X', g.getPlayerX().getSymbol());
        assertEquals('O', g.getPlayerO().getSymbol());
        assertEquals(g.getPlayerX(), g.getCurrentPlayer()); // X starts first
        assertEquals(GameStatus.IN_PROGRESS, g.getStatus());
    }
    
    @Test
    void testMakeMove() {
        Position pos = new Position(7, 7);
        
        // First move by player X
        assertTrue(game.makeMove(pos));
        assertEquals('X', game.getBoard().getSymbolAt(pos));
        assertEquals(game.getPlayerO(), game.getCurrentPlayer()); // Switched to O
        assertEquals(GameStatus.IN_PROGRESS, game.getStatus());
        
        // Second move by player O (computer in this case, but we're simulating human)
        Position pos2 = new Position(7, 8);
        assertTrue(game.makeMove(pos2));
        assertEquals('O', game.getBoard().getSymbolAt(pos2));
        assertEquals(game.getPlayerX(), game.getCurrentPlayer()); // Switched back to X
    }
    
    @Test
    void testMakeMoveOnOccupiedPosition() {
        Position pos = new Position(7, 7);
        
        // Place stone
        assertTrue(game.makeMove(pos));
        
        // Try to place stone on the same position
        assertFalse(game.makeMove(pos));
    }
    
    @Test
    void testMakeMoveAfterGameEnds() {
        // Simulate a win condition
        simulateWinForPlayerX();
        
        // Try to make another move after game ends
        Position pos = new Position(0, 0);
        assertFalse(game.makeMove(pos));
    }
    
    @Test
    void testMakeComputerMove() {
        // It's player X's turn initially, so computer move should return null
        assertNull(game.makeComputerMove());
        
        // Make a move to switch to computer player
        game.makeMove(new Position(7, 7));
        
        // Now it's computer's turn, makeComputerMove should work
        Position computerMove = game.makeComputerMove();
        assertNotNull(computerMove);
        assertEquals('O', game.getBoard().getSymbolAt(computerMove));
    }
    
    @Test
    void testCheckHorizontalWin() {
        // Place 5 X's in a horizontal line
        for (int i = 0; i < 5; i++) {
            game.makeMove(new Position(7, 5 + i));
            if (i < 4) { // Don't make the last O move
                game.makeMove(new Position(8, 5 + i)); // Block with O
            }
        }
        
        assertEquals(GameStatus.PLAYER_X_WINS, game.checkGameStatus());
    }
    
    @Test
    void testCheckVerticalWin() {
        // Place 5 X's in a vertical line
        for (int i = 0; i < 5; i++) {
            game.makeMove(new Position(5 + i, 7));
            if (i < 4) { // Don't make the last O move
                game.makeMove(new Position(5 + i, 8)); // Block with O
            }
        }
        
        assertEquals(GameStatus.PLAYER_X_WINS, game.checkGameStatus());
    }
    
    @Test
    void testCheckDiagonalWin() {
        // Place 5 X's in a diagonal line
        for (int i = 0; i < 5; i++) {
            game.makeMove(new Position(5 + i, 5 + i));
            if (i < 4) { // Don't make the last O move
                game.makeMove(new Position(5 + i, 6 + i)); // Block with O
            }
        }
        
        assertEquals(GameStatus.PLAYER_X_WINS, game.checkGameStatus());
    }
    
    @Test
    void testCheckDraw() {
        // Create a small board for easier testing
        Game smallGame = new Game(3, 3);
        Board board = smallGame.getBoard();
        
        // Fill the board without creating a win condition
        // Manually place stones to avoid win conditions
        smallGame.makeMove(new Position(0, 0)); // X
        smallGame.makeMove(new Position(0, 1)); // O
        smallGame.makeMove(new Position(1, 1)); // X
        smallGame.makeMove(new Position(1, 0)); // O
        smallGame.makeMove(new Position(1, 2)); // X
        smallGame.makeMove(new Position(0, 2)); // O
        smallGame.makeMove(new Position(2, 0)); // X
        smallGame.makeMove(new Position(2, 1)); // O
        smallGame.makeMove(new Position(2, 2)); // X
        
        assertEquals(GameStatus.DRAW, smallGame.checkGameStatus());
    }
    
    @Test
    void testReset() {
        // Make some moves
        game.makeMove(new Position(7, 7));
        game.makeMove(new Position(7, 8));
        
        // Reset the game
        game.reset();
        
        // Check that the game is reset
        assertEquals(game.getPlayerX(), game.getCurrentPlayer());
        assertEquals(GameStatus.IN_PROGRESS, game.getStatus());
        assertTrue(game.getBoard().isEmpty(new Position(7, 7)));
        assertTrue(game.getBoard().isEmpty(new Position(7, 8)));
    }
    
    /**
     * Helper method to simulate a win for player X.
     */
    private void simulateWinForPlayerX() {
        // Place 5 X's in a horizontal line
        for (int i = 0; i < 5; i++) {
            game.makeMove(new Position(7, 5 + i));
            if (i < 4) { // Don't make the last O move
                game.makeMove(new Position(8, 5 + i)); // Block with O
            }
        }
    }
}