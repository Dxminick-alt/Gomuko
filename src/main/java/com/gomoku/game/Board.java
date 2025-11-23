package com.gomoku.game;

import java.util.Arrays;

/**
 * Represents the game board for Go-Moku.
 * The board is an N x M grid where players place their stones.
 */
public class Board {
    
    private final int rows;
    private final int cols;
    private final char[][] grid;
    public static final char EMPTY = '.';
    
    /**
     * Creates a new board with the specified dimensions.
     * 
     * @param rows the number of rows
     * @param cols the number of columns
     */
    public Board(int rows, int cols) {
        if (rows <= 0 || cols <= 0) {
            throw new IllegalArgumentException("Board dimensions must be positive");
        }
        this.rows = rows;
        this.cols = cols;
        this.grid = new char[rows][cols];
        initializeBoard();
    }
    
    /**
     * Initializes the board with empty cells.
     */
    private void initializeBoard() {
        for (int i = 0; i < rows; i++) {
            Arrays.fill(grid[i], EMPTY);
        }
    }
    
    /**
     * Gets the number of rows on the board.
     * 
     * @return the number of rows
     */
    public int getRows() {
        return rows;
    }
    
    /**
     * Gets the number of columns on the board.
     * 
     * @return the number of columns
     */
    public int getCols() {
        return cols;
    }
    
    /**
     * Checks if a position is within the board boundaries.
     * 
     * @param position the position to check
     * @return true if the position is valid, false otherwise
     */
    public boolean isValidPosition(Position position) {
        return position != null && 
               position.getRow() >= 0 && position.getRow() < rows &&
               position.getCol() >= 0 && position.getCol() < cols;
    }
    
    /**
     * Checks if a cell at the specified position is empty.
     * 
     * @param position the position to check
     * @return true if the cell is empty, false otherwise
     */
    public boolean isEmpty(Position position) {
        if (!isValidPosition(position)) {
            return false;
        }
        return grid[position.getRow()][position.getCol()] == EMPTY;
    }
    
    /**
     * Places a stone on the board at the specified position.
     * 
     * @param position the position where to place the stone
     * @param symbol the symbol to place ('X' or 'O')
     * @throws IllegalArgumentException if the position is invalid or already occupied
     */
    public void placeStone(Position position, char symbol) {
        if (!isValidPosition(position)) {
            throw new IllegalArgumentException("Invalid position: " + position);
        }
        if (!isEmpty(position)) {
            throw new IllegalArgumentException("Position already occupied: " + position);
        }
        grid[position.getRow()][position.getCol()] = symbol;
    }
    
    /**
     * Gets the symbol at the specified position.
     * 
     * @param position the position to check
     * @return the symbol at the position, or EMPTY if the position is empty or invalid
     */
    public char getSymbolAt(Position position) {
        if (!isValidPosition(position)) {
            return EMPTY;
        }
        return grid[position.getRow()][position.getCol()];
    }
    
    /**
     * Removes a stone from the board at the specified position.
     * 
     * @param position the position from where to remove the stone
     */
    public void removeStone(Position position) {
        if (isValidPosition(position)) {
            grid[position.getRow()][position.getCol()] = EMPTY;
        }
    }
    
    /**
     * Checks if the board is full (no empty cells).
     * 
     * @return true if the board is full, false otherwise
     */
    public boolean isFull() {
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (grid[i][j] == EMPTY) {
                    return false;
                }
            }
        }
        return true;
    }
    
    /**
     * Creates a deep copy of this board.
     * 
     * @return a copy of this board
     */
    public Board copy() {
        Board copy = new Board(rows, cols);
        for (int i = 0; i < rows; i++) {
            System.arraycopy(grid[i], 0, copy.grid[i], 0, cols);
        }
        return copy;
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        
        Board board = (Board) obj;
        if (rows != board.rows || cols != board.cols) return false;
        
        for (int i = 0; i < rows; i++) {
            if (!Arrays.equals(grid[i], board.grid[i])) {
                return false;
            }
        }
        return true;
    }
    
    @Override
    public int hashCode() {
        int result = rows;
        result = 31 * result + cols;
        result = 31 * result + Arrays.deepHashCode(grid);
        return result;
    }
    
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        // Add column headers
        sb.append("  ");
        for (int j = 0; j < cols; j++) {
            sb.append(j % 10);
        }
        sb.append("\n");
        
        // Add rows with row numbers
        for (int i = 0; i < rows; i++) {
            sb.append(i % 10).append(" ");
            for (int j = 0; j < cols; j++) {
                sb.append(grid[i][j]);
            }
            sb.append("\n");
        }
        return sb.toString();
    }
}