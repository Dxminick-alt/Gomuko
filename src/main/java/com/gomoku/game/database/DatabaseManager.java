package com.gomoku.game.database;

import com.gomoku.game.Board;
import com.gomoku.game.Game;
import com.gomoku.game.GameStatus;
import com.gomoku.game.Player;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Manages database connections and operations for the Go-Moku game.
 */
public class DatabaseManager {
    
    private static final String DEFAULT_DB_URL = "jdbc:sqlite:gomoku.db";
        private String dbUrl;
    private static final String GAME_TABLE = "games";
    
    /**
     * Creates a new database manager with the default database URL.
     */
    public DatabaseManager() {
        this.dbUrl = DEFAULT_DB_URL;
    }
    
    /**
     * Creates a new database manager with a custom database URL.
     * 
     * @param dbUrl the database URL
     */
    public DatabaseManager(String dbUrl) {
        this.dbUrl = dbUrl;
    }
    
    /**
     * Initializes the database and creates the necessary tables if they don't exist.
     */
    public void initializeDatabase() throws SQLException {
        try (Connection conn = DriverManager.getConnection(dbUrl)) {
            if (conn != null) {
                createGamesTable(conn);
            }
        }
    }
    
    /**
     * Creates the games table if it doesn't exist.
     * 
     * @param conn the database connection
     * @throws SQLException if a database error occurs
     */
    private void createGamesTable(Connection conn) throws SQLException {
        String sql = "CREATE TABLE IF NOT EXISTS " + GAME_TABLE + " (" +
                     "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                     "player_x_name TEXT NOT NULL, " +
                     "player_o_name TEXT NOT NULL, " +
                     "board_rows INTEGER NOT NULL, " +
                     "board_cols INTEGER NOT NULL, " +
                     "board_state TEXT NOT NULL, " +
                     "current_player_symbol CHAR(1) NOT NULL, " +
                     "status TEXT NOT NULL, " +
                     "created_at TIMESTAMP NOT NULL, " +
                     "updated_at TIMESTAMP NOT NULL)";
        
        try (Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
        }
    }
    
    /**
     * Saves a game to the database.
     * 
     * @param game the game to save
     * @return the ID of the saved game record
     * @throws SQLException if a database error occurs
     */
    public int saveGame(Game game) throws SQLException {
        String sql = "INSERT INTO " + GAME_TABLE + " (" +
                     "player_x_name, player_o_name, board_rows, board_cols, board_state, " +
                     "current_player_symbol, status, created_at, updated_at) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = DriverManager.getConnection(dbUrl);
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            // Get game data
            Board board = game.getBoard();
            Player playerX = game.getPlayerX();
            Player playerO = game.getPlayerO();
            Player currentPlayer = game.getCurrentPlayer();
            
            // Set parameters
            pstmt.setString(1, playerX.getName());
            pstmt.setString(2, playerO.getName());
            pstmt.setInt(3, board.getRows());
            pstmt.setInt(4, board.getCols());
            pstmt.setString(5, boardToString(board));
            pstmt.setString(6, String.valueOf(currentPlayer.getSymbol()));
            pstmt.setString(7, game.getStatus().name());
            pstmt.setTimestamp(8, Timestamp.valueOf(LocalDateTime.now()));
            pstmt.setTimestamp(9, Timestamp.valueOf(LocalDateTime.now()));
            
            // Execute insert
            int affectedRows = pstmt.executeUpdate();
            
            if (affectedRows == 0) {
                throw new SQLException("Creating game failed, no rows affected.");
            }
            
            // Get generated ID
            try (ResultSet generatedKeys = pstmt.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    return generatedKeys.getInt(1);
                } else {
                    throw new SQLException("Creating game failed, no ID obtained.");
                }
            }
        }
    }
    
    /**
     * Loads a game from the database by ID.
     * 
     * @param id the ID of the game to load
     * @return the loaded game, or null if not found
     * @throws SQLException if a database error occurs
     */
    public Game loadGame(int id) throws SQLException {
        String sql = "SELECT * FROM " + GAME_TABLE + " WHERE id = ?";
        
        try (Connection conn = DriverManager.getConnection(dbUrl);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return resultSetToGame(rs);
                }
            }
        }
        
        return null;
    }
    
    /**
     * Gets all saved games from the database.
     * 
     * @return a list of all saved games
     * @throws SQLException if a database error occurs
     */
    public List<GameRecord> getAllGames() throws SQLException {
        List<GameRecord> games = new ArrayList<>();
        String sql = "SELECT * FROM " + GAME_TABLE + " ORDER BY created_at DESC";
        
        try (Connection conn = DriverManager.getConnection(dbUrl);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                games.add(resultSetToGameRecord(rs));
            }
        }
        
        return games;
    }
    
    /**
     * Updates a game in the database.
     * 
     * @param id the ID of the game to update
     * @param game the game data to update
     * @throws SQLException if a database error occurs
     */
    public void updateGame(int id, Game game) throws SQLException {
        String sql = "UPDATE " + GAME_TABLE + " SET " +
                     "player_x_name = ?, player_o_name = ?, board_rows = ?, board_cols = ?, board_state = ?, " +
                     "current_player_symbol = ?, status = ?, updated_at = ? " +
                     "WHERE id = ?";
        
        try (Connection conn = DriverManager.getConnection(dbUrl);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            // Get game data
            Board board = game.getBoard();
            Player playerX = game.getPlayerX();
            Player playerO = game.getPlayerO();
            Player currentPlayer = game.getCurrentPlayer();
            
            // Set parameters
            pstmt.setString(1, playerX.getName());
            pstmt.setString(2, playerO.getName());
            pstmt.setInt(3, board.getRows());
            pstmt.setInt(4, board.getCols());
            pstmt.setString(5, boardToString(board));
            pstmt.setString(6, String.valueOf(currentPlayer.getSymbol()));
            pstmt.setString(7, game.getStatus().name());
            pstmt.setTimestamp(8, Timestamp.valueOf(LocalDateTime.now()));
            pstmt.setInt(9, id);
            
            // Execute update
            pstmt.executeUpdate();
        }
    }
    
    /**
     * Deletes a game from the database.
     * 
     * @param id the ID of the game to delete
     * @throws SQLException if a database error occurs
     */
    public void deleteGame(int id) throws SQLException {
        String sql = "DELETE FROM " + GAME_TABLE + " WHERE id = ?";
        
        try (Connection conn = DriverManager.getConnection(dbUrl);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
        }
    }
    
    /**
     * Converts a Board object to a string representation.
     * 
     * @param board the board to convert
     * @return the string representation of the board
     */
    private String boardToString(Board board) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < board.getRows(); i++) {
            for (int j = 0; j < board.getCols(); j++) {
                sb.append(board.getSymbolAt(new com.gomoku.game.Position(i, j)));
            }
            if (i < board.getRows() - 1) {
                sb.append("|"); // Row separator
            }
        }
        return sb.toString();
    }
    
    /**
     * Converts a string representation back to a Board object.
     * 
     * @param boardString the string representation of the board
     * @param rows the number of rows
     * @param cols the number of columns
     * @return the Board object
     */
    private Board stringToBoard(String boardString, int rows, int cols) {
        Board board = new Board(rows, cols);
        String[] rowStrings = boardString.split("\\|");
        
        for (int i = 0; i < rows && i < rowStrings.length; i++) {
            String rowString = rowStrings[i];
            for (int j = 0; j < cols && j < rowString.length(); j++) {
                char symbol = rowString.charAt(j);
                if (symbol != Board.EMPTY) {
                    board.placeStone(new com.gomoku.game.Position(i, j), symbol);
                }
            }
        }
        
        return board;
    }
    
    /**
     * Converts a ResultSet to a Game object.
     * 
     * @param rs the ResultSet
     * @return the Game object
     * @throws SQLException if a database error occurs
     */
    private Game resultSetToGame(ResultSet rs) throws SQLException {
        int rows = rs.getInt("board_rows");
        int cols = rs.getInt("board_cols");
        String boardState = rs.getString("board_state");
        
        // Create game with board dimensions
        Game game = new Game(rows, cols);
        
        // TODO: Implement loading of full game state
        // This would require more complex logic to restore the exact game state
        
        return game;
    }
    
    /**
     * Converts a ResultSet to a GameRecord object.
     * 
     * @param rs the ResultSet
     * @return the GameRecord object
     * @throws SQLException if a database error occurs
     */
    private GameRecord resultSetToGameRecord(ResultSet rs) throws SQLException {
        GameRecord record = new GameRecord();
        record.setId(rs.getInt("id"));
        record.setPlayerXName(rs.getString("player_x_name"));
        record.setPlayerOName(rs.getString("player_o_name"));
        record.setBoardRows(rs.getInt("board_rows"));
        record.setBoardCols(rs.getInt("board_cols"));
        record.setBoardState(rs.getString("board_state"));
        record.setCurrentPlayerSymbol(rs.getString("current_player_symbol").charAt(0));
        record.setStatus(GameStatus.valueOf(rs.getString("status")));
        record.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime());
        record.setUpdatedAt(rs.getTimestamp("updated_at").toLocalDateTime());
        return record;
    }
}