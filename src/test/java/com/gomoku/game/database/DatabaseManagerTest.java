package com.gomoku.game.database;

import com.gomoku.game.Game;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.io.TempDir;
import java.nio.file.Path;
import java.sql.SQLException;
import java.io.File;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the DatabaseManager class.
 */
public class DatabaseManagerTest {
    
    private DatabaseManager dbManager;
    
    @TempDir
    Path tempDir;
    
    @BeforeEach
    void setUp() {
        // Use a test-specific database file
        String testDbUrl = "jdbc:sqlite:" + tempDir.toString() + "/test-gomoku.db";
        dbManager = new DatabaseManager(testDbUrl);
    }
    
    @Test
    void testInitializeDatabase() {
        assertDoesNotThrow(() -> dbManager.initializeDatabase());
    }
    
    @Test
    void testSaveAndLoadGame() throws SQLException {
        dbManager.initializeDatabase();
        
        // Create a new game
        Game game = new Game(10, 10);
        
        // Save the game
        int gameId = dbManager.saveGame(game);
        assertTrue(gameId > 0);
        
        // Load the game
        Game loadedGame = dbManager.loadGame(gameId);
        assertNotNull(loadedGame);
        // Note: Full game state loading is not yet implemented in the DatabaseManager
    }
    
    @Test
    void testGetAllGames() throws SQLException {
        dbManager.initializeDatabase();
        
        // Initially there should be no games
        assertTrue(dbManager.getAllGames().isEmpty());
        
        // Save a game
        Game game = new Game(10, 10);
        int gameId = dbManager.saveGame(game);
        assertTrue(gameId > 0);
        
        // Now there should be one game
        assertEquals(1, dbManager.getAllGames().size());
    }
    
    @Test
    void testUpdateGame() throws SQLException {
        dbManager.initializeDatabase();
        
        // Create and save a game
        Game game = new Game(10, 10);
        int gameId = dbManager.saveGame(game);
        
        // Update the game
        assertDoesNotThrow(() -> dbManager.updateGame(gameId, game));
    }
    
    @Test
    void testDeleteGame() throws SQLException {
        dbManager.initializeDatabase();
        
        // Create and save a game
        Game game = new Game(10, 10);
        int gameId = dbManager.saveGame(game);
        
        // Delete the game
        assertDoesNotThrow(() -> dbManager.deleteGame(gameId));
        
        // Try to load the deleted game
        assertNull(dbManager.loadGame(gameId));
    }
}