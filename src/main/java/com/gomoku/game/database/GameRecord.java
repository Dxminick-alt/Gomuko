package com.gomoku.game.database;

import com.gomoku.game.Board;
import com.gomoku.game.GameStatus;

import java.time.LocalDateTime;

/**
 * Represents a saved game record in the database.
 */
public class GameRecord {
    
    private int id;
    private String playerXName;
    private String playerOName;
    private int boardRows;
    private int boardCols;
    private String boardState;
    private char currentPlayerSymbol;
    private GameStatus status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    
    /**
     * Creates a new game record.
     */
    public GameRecord() {
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }
    
    /**
     * Creates a new game record with the specified values.
     * 
     * @param id the record ID
     * @param playerXName the name of player X
     * @param playerOName the name of player O
     * @param boardRows the number of rows on the board
     * @param boardCols the number of columns on the board
     * @param boardState the string representation of the board state
     * @param currentPlayerSymbol the symbol of the current player
     * @param status the game status
     * @param createdAt the creation timestamp
     * @param updatedAt the last update timestamp
     */
    public GameRecord(int id, String playerXName, String playerOName, int boardRows, int boardCols,
                      String boardState, char currentPlayerSymbol, GameStatus status, 
                      LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.id = id;
        this.playerXName = playerXName;
        this.playerOName = playerOName;
        this.boardRows = boardRows;
        this.boardCols = boardCols;
        this.boardState = boardState;
        this.currentPlayerSymbol = currentPlayerSymbol;
        this.status = status;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }
    
    /**
     * Gets the record ID.
     * 
     * @return the record ID
     */
    public int getId() {
        return id;
    }
    
    /**
     * Sets the record ID.
     * 
     * @param id the record ID
     */
    public void setId(int id) {
        this.id = id;
    }
    
    /**
     * Gets the name of player X.
     * 
     * @return the name of player X
     */
    public String getPlayerXName() {
        return playerXName;
    }
    
    /**
     * Sets the name of player X.
     * 
     * @param playerXName the name of player X
     */
    public void setPlayerXName(String playerXName) {
        this.playerXName = playerXName;
    }
    
    /**
     * Gets the name of player O.
     * 
     * @return the name of player O
     */
    public String getPlayerOName() {
        return playerOName;
    }
    
    /**
     * Sets the name of player O.
     * 
     * @param playerOName the name of player O
     */
    public void setPlayerOName(String playerOName) {
        this.playerOName = playerOName;
    }
    
    /**
     * Gets the number of rows on the board.
     * 
     * @return the number of rows
     */
    public int getBoardRows() {
        return boardRows;
    }
    
    /**
     * Sets the number of rows on the board.
     * 
     * @param boardRows the number of rows
     */
    public void setBoardRows(int boardRows) {
        this.boardRows = boardRows;
    }
    
    /**
     * Gets the number of columns on the board.
     * 
     * @return the number of columns
     */
    public int getBoardCols() {
        return boardCols;
    }
    
    /**
     * Sets the number of columns on the board.
     * 
     * @param boardCols the number of columns
     */
    public void setBoardCols(int boardCols) {
        this.boardCols = boardCols;
    }
    
    /**
     * Gets the string representation of the board state.
     * 
     * @return the board state
     */
    public String getBoardState() {
        return boardState;
    }
    
    /**
     * Sets the string representation of the board state.
     * 
     * @param boardState the board state
     */
    public void setBoardState(String boardState) {
        this.boardState = boardState;
    }
    
    /**
     * Gets the symbol of the current player.
     * 
     * @return the current player's symbol
     */
    public char getCurrentPlayerSymbol() {
        return currentPlayerSymbol;
    }
    
    /**
     * Sets the symbol of the current player.
     * 
     * @param currentPlayerSymbol the current player's symbol
     */
    public void setCurrentPlayerSymbol(char currentPlayerSymbol) {
        this.currentPlayerSymbol = currentPlayerSymbol;
    }
    
    /**
     * Gets the game status.
     * 
     * @return the game status
     */
    public GameStatus getStatus() {
        return status;
    }
    
    /**
     * Sets the game status.
     * 
     * @param status the game status
     */
    public void setStatus(GameStatus status) {
        this.status = status;
    }
    
    /**
     * Gets the creation timestamp.
     * 
     * @return the creation timestamp
     */
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    
    /**
     * Sets the creation timestamp.
     * 
     * @param createdAt the creation timestamp
     */
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
    
    /**
     * Gets the last update timestamp.
     * 
     * @return the last update timestamp
     */
    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }
    
    /**
     * Sets the last update timestamp.
     * 
     * @param updatedAt the last update timestamp
     */
    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        
        GameRecord that = (GameRecord) obj;
        return id == that.id;
    }
    
    @Override
    public int hashCode() {
        return id;
    }
    
    @Override
    public String toString() {
        return "GameRecord{" +
                "id=" + id +
                ", playerXName='" + playerXName + '\'' +
                ", playerOName='" + playerOName + '\'' +
                ", boardRows=" + boardRows +
                ", boardCols=" + boardCols +
                ", currentPlayerSymbol=" + currentPlayerSymbol +
                ", status=" + status +
                ", createdAt=" + createdAt +
                ", updatedAt=" + updatedAt +
                '}';
    }
}