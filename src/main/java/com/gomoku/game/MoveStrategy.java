package com.gomoku.game;

/**
 * Strategy interface for computer player move selection.
 */
public interface MoveStrategy {
    
    /**
     * Selects a move for the computer player.
     * 
     * @param game the current game state
     * @return the selected position, or null if no move is possible
     */
    Position selectMove(Game game);
}