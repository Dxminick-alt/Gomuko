package com.gomoku.game;

import java.util.List;
import java.util.Random;

/**
 * Move strategy that selects a random valid move.
 */
public class RandomMoveStrategy implements MoveStrategy {
    
    private final Random random;
    
    /**
     * Creates a new random move strategy.
     */
    public RandomMoveStrategy() {
        this.random = new Random();
    }
    
    /**
     * Selects a random move from the available empty positions.
     * 
     * @param game the current game state
     * @return a randomly selected position, or null if no moves are available
     */
    @Override
    public Position selectMove(Game game) {
        Board board = game.getBoard();
        List<Position> emptyPositions = getEmptyPositions(board);
        
        if (emptyPositions.isEmpty()) {
            return null;
        }
        
        return emptyPositions.get(random.nextInt(emptyPositions.size()));
    }
    
    /**
     * Gets all empty positions on the board.
     * 
     * @param board the board to check
     * @return a list of all empty positions
     */
    private List<Position> getEmptyPositions(Board board) {
        List<Position> emptyPositions = new java.util.ArrayList<>();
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
}