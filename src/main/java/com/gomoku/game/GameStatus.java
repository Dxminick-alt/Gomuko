package com.gomoku.game;

/**
 * Enumeration representing the possible states of a Go-Moku game.
 */
public enum GameStatus {
    /**
     * The game is in progress.
     */
    IN_PROGRESS,
    
    /**
     * Player X has won the game.
     */
    PLAYER_X_WINS,
    
    /**
     * Player O has won the game.
     */
    PLAYER_O_WINS,
    
    /**
     * The game ended in a draw.
     */
    DRAW
}