package com.gomoku.game;

/**
 * Represents a position on the Go-Moku game board.
 * Positions are zero-indexed, with (0,0) being the top-left corner.
 */
public class Position {
    
    private final int row;
    private final int col;
    
    /**
     * Creates a new position with the specified row and column.
     * 
     * @param row the row index (0-based)
     * @param col the column index (0-based)
     */
    public Position(int row, int col) {
        this.row = row;
        this.col = col;
    }
    
    /**
     * Gets the row index of this position.
     * 
     * @return the row index
     */
    public int getRow() {
        return row;
    }
    
    /**
     * Gets the column index of this position.
     * 
     * @return the column index
     */
    public int getCol() {
        return col;
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        
        Position position = (Position) obj;
        return row == position.row && col == position.col;
    }
    
    @Override
    public int hashCode() {
        int result = row;
        result = 31 * result + col;
        return result;
    }
    
    @Override
    public String toString() {
        return "Position{row=" + row + ", col=" + col + '}';
    }
}