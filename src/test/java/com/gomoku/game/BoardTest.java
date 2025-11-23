package com.gomoku.game;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the Board class.
 */
public class BoardTest {
    
    private Board board;
    
    @BeforeEach
    void setUp() {
        board = new Board(15, 15); // Standard 15x15 board
    }
    
    @Test
    void testConstructorWithValidDimensions() {
        Board b = new Board(10, 20);
        assertEquals(10, b.getRows());
        assertEquals(20, b.getCols());
    }
    
    @Test
    void testConstructorWithInvalidDimensions() {
        assertThrows(IllegalArgumentException.class, () -> new Board(0, 15));
        assertThrows(IllegalArgumentException.class, () -> new Board(15, 0));
        assertThrows(IllegalArgumentException.class, () -> new Board(-1, 15));
        assertThrows(IllegalArgumentException.class, () -> new Board(15, -1));
    }
    
    @Test
    void testIsValidPosition() {
        // Test valid positions
        assertTrue(board.isValidPosition(new Position(0, 0)));
        assertTrue(board.isValidPosition(new Position(14, 14)));
        assertTrue(board.isValidPosition(new Position(7, 7)));
        
        // Test invalid positions
        assertFalse(board.isValidPosition(new Position(-1, 0)));
        assertFalse(board.isValidPosition(new Position(0, -1)));
        assertFalse(board.isValidPosition(new Position(15, 0)));
        assertFalse(board.isValidPosition(new Position(0, 15)));
        assertFalse(board.isValidPosition(new Position(20, 20)));
        assertFalse(board.isValidPosition(null));
    }
    
    @Test
    void testIsEmpty() {
        Position pos = new Position(5, 5);
        
        // Initially empty
        assertTrue(board.isEmpty(pos));
        
        // Place a stone
        board.placeStone(pos, 'X');
        assertFalse(board.isEmpty(pos));
        
        // Invalid position
        assertFalse(board.isEmpty(new Position(-1, -1)));
    }
    
    @Test
    void testPlaceStone() {
        Position pos = new Position(5, 5);
        char symbol = 'X';
        
        // Place stone
        board.placeStone(pos, symbol);
        assertEquals(symbol, board.getSymbolAt(pos));
        
        // Try to place stone in occupied position
        assertThrows(IllegalArgumentException.class, () -> board.placeStone(pos, 'O'));
        
        // Try to place stone in invalid position
        assertThrows(IllegalArgumentException.class, () -> board.placeStone(new Position(-1, -1), 'X'));
    }
    
    @Test
    void testGetSymbolAt() {
        Position pos = new Position(5, 5);
        
        // Empty position
        assertEquals(Board.EMPTY, board.getSymbolAt(pos));
        
        // Position with stone
        board.placeStone(pos, 'X');
        assertEquals('X', board.getSymbolAt(pos));
        
        // Invalid position
        assertEquals(Board.EMPTY, board.getSymbolAt(new Position(-1, -1)));
    }
    
    @Test
    void testRemoveStone() {
        Position pos = new Position(5, 5);
        
        // Place and remove stone
        board.placeStone(pos, 'X');
        assertEquals('X', board.getSymbolAt(pos));
        
        board.removeStone(pos);
        assertEquals(Board.EMPTY, board.getSymbolAt(pos));
        
        // Remove from empty position (should not throw exception)
        assertDoesNotThrow(() -> board.removeStone(pos));
        
        // Remove from invalid position (should not throw exception)
        assertDoesNotThrow(() -> board.removeStone(new Position(-1, -1)));
    }
    
    @Test
    void testIsFull() {
        Board smallBoard = new Board(2, 2);
        
        // Initially not full
        assertFalse(smallBoard.isFull());
        
        // Fill the board
        smallBoard.placeStone(new Position(0, 0), 'X');
        smallBoard.placeStone(new Position(0, 1), 'O');
        smallBoard.placeStone(new Position(1, 0), 'X');
        smallBoard.placeStone(new Position(1, 1), 'O');
        
        // Now it should be full
        assertTrue(smallBoard.isFull());
    }
    
    @Test
    void testCopy() {
        Board original = new Board(3, 3);
        original.placeStone(new Position(1, 1), 'X');
        
        Board copy = original.copy();
        
        // Copy should have same dimensions
        assertEquals(original.getRows(), copy.getRows());
        assertEquals(original.getCols(), copy.getCols());
        
        // Copy should have same content
        for (int i = 0; i < original.getRows(); i++) {
            for (int j = 0; j < original.getCols(); j++) {
                Position pos = new Position(i, j);
                assertEquals(original.getSymbolAt(pos), copy.getSymbolAt(pos));
            }
        }
        
        // Modifying copy should not affect original
        copy.placeStone(new Position(0, 0), 'O');
        assertEquals(Board.EMPTY, original.getSymbolAt(new Position(0, 0)));
        assertEquals('O', copy.getSymbolAt(new Position(0, 0)));
    }
    
    @Test
    void testEqualsAndHashCode() {
        Board board1 = new Board(15, 15);
        Board board2 = new Board(15, 15);
        Board board3 = new Board(10, 10);
        
        // Same boards should be equal
        assertEquals(board1, board2);
        assertEquals(board1.hashCode(), board2.hashCode());
        
        // Different boards should not be equal
        assertNotEquals(board1, board3);
        assertNotEquals(board1.hashCode(), board3.hashCode());
        
        // Board should be equal to itself
        assertEquals(board1, board1);
        
        // Board should not be equal to null or different object
        assertNotEquals(null, board1);
        assertNotEquals("string", board1);
        
        // Boards with same dimensions but different content should not be equal
        board1.placeStone(new Position(0, 0), 'X');
        assertNotEquals(board1, board2);
    }
    
    @Test
    void testToString() {
        Board smallBoard = new Board(3, 3);
        String boardString = smallBoard.toString();
        
        // Should contain expected elements
        assertTrue(boardString.contains("  012")); // Column headers
        assertTrue(boardString.contains("0 ...")); // Row 0
        assertTrue(boardString.contains("1 ...")); // Row 1
        assertTrue(boardString.contains("2 ...")); // Row 2
    }
}