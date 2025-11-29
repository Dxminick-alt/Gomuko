package com.gomoku.game;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Represents a Go-Moku game between two players.
 * One player is human and the other is computer-controlled.
 */
public class Game {
    
    private Board board;
    private final Player playerX;
    private final Player playerO;
    private Player currentPlayer;
    private GameStatus status;
    private final Random random;
    
    /**
     * Creates a new Go-Moku game with the specified board dimensions.
     * 
     * @param rows the number of rows on the board
     * @param cols the number of columns on the board
     */
    public Game(int rows, int cols) {
        this.board = new Board(rows, cols);
        this.playerX = new Player("Player X", PlayerType.HUMAN, 'X');
        this.playerO = new Player("Computer", PlayerType.COMPUTER, 'O');
        this.currentPlayer = playerX; // X always starts
        this.status = GameStatus.IN_PROGRESS;
        this.random = new Random();
    }
    
    /**
     * Gets the current board state.
     * 
     * @return the current board
     */
    public Board getBoard() {
        return board;
    }
    
    /**
     * Gets the player X.
     * 
     * @return player X
     */
    public Player getPlayerX() {
        return playerX;
    }
    
    /**
     * Gets the player O.
     * 
     * @return player O
     */
    public Player getPlayerO() {
        return playerO;
    }
    
    /**
     * Gets the current player.
     * 
     * @return the current player
     */
    public Player getCurrentPlayer() {
        return currentPlayer;
    }
    
    /**
     * Gets the current game status.
     * 
     * @return the game status
     */
    public GameStatus getStatus() {
        return status;
    }
    
    /**
     * Makes a move at the specified position for the current player.
     * 
     * @param position the position where to place the stone
     * @return true if the move was successful, false otherwise
     */
    public boolean makeMove(Position position) {
        if (status != GameStatus.IN_PROGRESS) {
            return false;
        }
        
        if (!board.isEmpty(position)) {
            return false;
        }
        
        board.placeStone(position, currentPlayer.getSymbol());
        status = checkGameStatus();
        
        if (status == GameStatus.IN_PROGRESS) {
            switchPlayer();
        }
        
        return true;
    }
    
    /**
     * Makes a random move for the computer player.
     * This method should only be called when it's the computer's turn.
     * 
     * @return the position where the computer placed its stone, or null if the game is not in progress
     */
    public Position makeComputerMove() {
        if (status != GameStatus.IN_PROGRESS || currentPlayer.getType() != PlayerType.COMPUTER) {
            return null;
        }
        
        List<Position> emptyPositions = getEmptyPositions();
        if (emptyPositions.isEmpty()) {
            return null;
        }
        
        Position randomPosition = emptyPositions.get(random.nextInt(emptyPositions.size()));
        makeMove(randomPosition);
        return randomPosition;
    }
    
    /**
     * Gets all empty positions on the board.
     * 
     * @return a list of all empty positions
     */
    private List<Position> getEmptyPositions() {
        List<Position> emptyPositions = new ArrayList<>();
        for (int i = 0; i < board.getRows(); i++) {
            for (int j = 0; j < board.getCols(); j++) {
                Position pos = new Position(i, j);
                if (board.isEmpty(pos)) {
                    emptyPositions.add(pos);
                }
            }
        }
        return emptyPositions;
    }
    
    /**
     * Switches to the other player.
     */
    private void switchPlayer() {
        currentPlayer = (currentPlayer == playerX) ? playerO : playerX;
    }
    
    /**
     * Checks the current game status (win, draw, or in progress).
     * 
     * @return the current game status
     */
    public GameStatus checkGameStatus() {
        // Check for win conditions
        if (checkWin(playerX.getSymbol())) {
            return GameStatus.PLAYER_X_WINS;
        }
        
        if (checkWin(playerO.getSymbol())) {
            return GameStatus.PLAYER_O_WINS;
        }
        
        // Check for draw
        if (board.isFull()) {
            return GameStatus.DRAW;
        }
        
        return GameStatus.IN_PROGRESS;
    }
    
    /**
     * Checks if the specified player has won.
     * 
     * @param symbol the symbol of the player to check
     * @return true if the player has won, false otherwise
     */
    private boolean checkWin(char symbol) {
        // Check horizontal, vertical, and diagonal lines
        for (int i = 0; i < board.getRows(); i++) {
            for (int j = 0; j < board.getCols(); j++) {
                if (checkDirection(symbol, i, j, 1, 0) ||  // Horizontal
                    checkDirection(symbol, i, j, 0, 1) ||  // Vertical
                    checkDirection(symbol, i, j, 1, 1) ||  // Diagonal \
                    checkDirection(symbol, i, j, 1, -1)) { // Diagonal /
                    return true;
                }
            }
        }
        return false;
    }
    
    /**
     * Checks for five consecutive stones in a given direction.
     * 
     * @param symbol the symbol to check for
     * @param startRow the starting row
     * @param startCol the starting column
     * @param deltaRow the row increment
     * @param deltaCol the column increment
     * @return true if five consecutive stones are found, false otherwise
     */
    private boolean checkDirection(char symbol, int startRow, int startCol, int deltaRow, int deltaCol) {
        int count = 0;
        int row = startRow;
        int col = startCol;
        
        // Count consecutive stones in the positive direction
        while (row >= 0 && row < board.getRows() && 
               col >= 0 && col < board.getCols() && 
               board.getSymbolAt(new Position(row, col)) == symbol) {
            count++;
            row += deltaRow;
            col += deltaCol;
        }
        
        // Check if we have at least 5 in a row
        return count >= 5;
    }
    
    /**
     * Resets the game to its initial state.
     */
    public void reset() {
        // Create a new board with the same dimensions
        this.board = new Board(board.getRows(), board.getCols());
        this.currentPlayer = playerX; // X always starts
        this.status = GameStatus.IN_PROGRESS;
    }
    
    @Override
    public String toString() {
        return "Game{" +
                "currentPlayer=" + currentPlayer +
                ", status=" + status +
                "}\n" + board.toString();
    }
}