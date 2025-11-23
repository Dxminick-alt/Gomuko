package com.gomoku.game.ui;

import com.gomoku.game.*;
import com.gomoku.game.database.DatabaseManager;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.SQLException;
import java.util.Scanner;

/**
 * Main application class for the Go-Moku game with command-line interface.
 */
public class GomokuApp {
    
    private static final Logger logger = LoggerFactory.getLogger(GomokuApp.class);
    
    private Game game;
    private final Scanner scanner;
    private final DatabaseManager dbManager;
    private boolean gameRunning;
    
    /**
     * Creates a new Go-Moku application.
     */
    public GomokuApp() {
        this.scanner = new Scanner(System.in);
        this.dbManager = new DatabaseManager();
        this.gameRunning = true;
        initializeDatabase();
    }
    
    /**
     * Initializes the database.
     */
    private void initializeDatabase() {
        try {
            dbManager.initializeDatabase();
            logger.info("Database initialized successfully");
        } catch (SQLException e) {
            logger.error("Failed to initialize database", e);
            System.out.println("Warning: Database initialization failed. Game saving/loading may not work.");
        }
    }
    
    /**
     * Starts the application.
     */
    public void start() {
        logger.info("Starting Go-Moku game application");
        System.out.println("Welcome to Go-Moku (Five in a Row)!");
        System.out.println("====================================");
        
        while (gameRunning) {
            showMainMenu();
            int choice = getIntInput();
            
            switch (choice) {
                case 1:
                    startNewGame();
                    break;
                case 2:
                    loadGame();
                    break;
                case 3:
                    showGameRules();
                    break;
                case 4:
                    gameRunning = false;
                    System.out.println("Thank you for playing Go-Moku!");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
        
        scanner.close();
        logger.info("Application shutdown");
    }
    
    /**
     * Shows the main menu.
     */
    private void showMainMenu() {
        System.out.println("\n--- Main Menu ---");
        System.out.println("1. Start New Game");
        System.out.println("2. Load Saved Game");
        System.out.println("3. Show Game Rules");
        System.out.println("4. Exit");
        System.out.print("Enter your choice: ");
    }
    
    /**
     * Starts a new game.
     */
    private void startNewGame() {
        logger.info("Starting new game");
        System.out.println("\n--- Starting New Game ---");
        
        // Get board dimensions
        System.out.print("Enter board rows (default 15): ");
        int rows = getIntInputWithDefault(15);
        
        System.out.print("Enter board columns (default 15): ");
        int cols = getIntInputWithDefault(15);
        
        // Create new game
        game = new Game(rows, cols);
        System.out.println("New game started!");
        playGame();
    }
    
    /**
     * Loads a saved game.
     */
    private void loadGame() {
        System.out.println("\n--- Load Saved Game ---");
        System.out.println("Loading saved games is not yet implemented.");
        // TODO: Implement game loading functionality
    }
    
    /**
     * Shows the game rules.
     */
    private void showGameRules() {
        System.out.println("\n--- Game Rules ---");
        System.out.println("Go-Moku (Five in a Row) Rules:");
        System.out.println("1. Players take turns placing stones on the board.");
        System.out.println("2. The first player to get five stones in a row (horizontally, vertically, or diagonally) wins.");
        System.out.println("3. Player X always goes first.");
        System.out.println("4. Stones cannot be moved or removed once placed.");
        System.out.println("5. The game ends when a player gets five in a row or the board is full (draw).");
    }
    
    /**
     * Plays the current game.
     */
    private void playGame() {
        while (game.getStatus() == GameStatus.IN_PROGRESS) {
            System.out.println("\n" + game.getBoard());
            System.out.println("Current player: " + game.getCurrentPlayer().getName() + " (" + game.getCurrentPlayer().getSymbol() + ")");
            
            if (game.getCurrentPlayer().getType() == PlayerType.HUMAN) {
                handleHumanMove();
            } else {
                handleComputerMove();
            }
            
            // Check game status
            GameStatus status = game.checkGameStatus();
            if (status != GameStatus.IN_PROGRESS) {
                System.out.println("\n" + game.getBoard());
                switch (status) {
                    case PLAYER_X_WINS:
                        System.out.println("Congratulations! Player X wins!");
                        break;
                    case PLAYER_O_WINS:
                        System.out.println("Computer wins!");
                        break;
                    case DRAW:
                        System.out.println("The game is a draw!");
                        break;
                }
                break;
            }
        }
    }
    
    /**
     * Handles a human player's move.
     */
    private void handleHumanMove() {
        System.out.println("Enter your move (row and column separated by space, or 'save' to save the game):");
        System.out.print("Row Column: ");
        
        String input = scanner.nextLine().trim();
        if ("save".equalsIgnoreCase(input)) {
            saveGame();
            return;
        }
        
        String[] parts = input.split("\\s+");
        if (parts.length != 2) {
            System.out.println("Invalid input. Please enter row and column separated by space.");
            return;
        }
        
        try {
            int row = Integer.parseInt(parts[0]);
            int col = Integer.parseInt(parts[1]);
            Position position = new Position(row, col);
            
            if (!game.makeMove(position)) {
                System.out.println("Invalid move. Please try again.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Please enter numeric values for row and column.");
        }
    }
    
    /**
     * Handles the computer player's move.
     */
    private void handleComputerMove() {
        System.out.println("Computer is thinking...");
        try {
            Thread.sleep(1000); // Simulate thinking time
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        Position move = game.makeComputerMove();
        if (move != null) {
            System.out.println("Computer placed at: " + move.getRow() + " " + move.getCol());
        }
    }
    
    /**
     * Saves the current game.
     */
    private void saveGame() {
        System.out.println("Saving game...");
        try {
            int gameId = dbManager.saveGame(game);
            System.out.println("Game saved with ID: " + gameId);
        } catch (SQLException e) {
            logger.error("Failed to save game", e);
            System.out.println("Failed to save game: " + e.getMessage());
        }
    }
    
    /**
     * Gets an integer input from the user.
     * 
     * @return the integer input, or -1 if invalid
     */
    private int getIntInput() {
        try {
            String input = scanner.nextLine().trim();
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            return -1;
        }
    }
    
    /**
     * Gets an integer input from the user with a default value.
     * 
     * @param defaultValue the default value to use if input is invalid
     * @return the integer input or default value
     */
    private int getIntInputWithDefault(int defaultValue) {
        try {
            String input = scanner.nextLine().trim();
            if (input.isEmpty()) {
                return defaultValue;
            }
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            return defaultValue;
        }
    }
    
    /**
     * Main method to start the application.
     * 
     * @param args command line arguments
     */
    public static void main(String[] args) {
        GomokuApp app = new GomokuApp();
        app.start();
    }
}