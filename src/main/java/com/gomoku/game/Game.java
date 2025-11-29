package com.gomoku.game;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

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

    public Board getBoard() {
        return board;
    }

    public Player getPlayerX() {
        return playerX;
    }

    public Player getPlayerO() {
        return playerO;
    }

    public Player getCurrentPlayer() {
        return currentPlayer;
    }

    public GameStatus getStatus() {
        return status;
    }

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

    private void switchPlayer() {
        currentPlayer = (currentPlayer == playerX) ? playerO : playerX;
    }

    public GameStatus checkGameStatus() {
        if (checkWin(playerX.getSymbol())) {
            return GameStatus.PLAYER_X_WINS;
        }

        if (checkWin(playerO.getSymbol())) {
            return GameStatus.PLAYER_O_WINS;
        }

        if (board.isFull()) {
            return GameStatus.DRAW;
        }

        return GameStatus.IN_PROGRESS;
    }

    private boolean checkWin(char symbol) {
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

    private boolean checkDirection(char symbol, int startRow, int startCol, int deltaRow, int deltaCol) {
        int count = 0;
        int row = startRow;
        int col = startCol;

        while (row >= 0 && row < board.getRows() &&
                col >= 0 && col < board.getCols() &&
                board.getSymbolAt(new Position(row, col)) == symbol) {
            count++;
            row += deltaRow;
            col += deltaCol;
        }

        return count >= 5;
    }

    public void reset() {
        this.board = new Board(board.getRows(), board.getCols());
        this.currentPlayer = playerX;
        this.status = GameStatus.IN_PROGRESS;
    }

    @Override
    public String toString() {
        return "Game{" +
                "currentPlayer=" + currentPlayer +
                ", status=" + status +
                "}\n" + board.toString();
    }

    // --------------------------------------------------------------
    // MAIN METHOD — FULLY JAVA 11 COMPATIBLE
    // --------------------------------------------------------------
    public static void main(String[] args) {
        Game game = new Game(15, 15);
        Scanner scanner = new Scanner(System.in);

        System.out.println("Welcome to Go-Moku!");
        System.out.println("Player X = You (human)");
        System.out.println("Player O = Computer");
        System.out.println("Enter moves as: row col  (example: 7 7)");
        System.out.println();

        while (game.getStatus() == GameStatus.IN_PROGRESS) {
            System.out.println(game.getBoard());
            System.out.println("Current player: " + game.getCurrentPlayer().getName() +
                    " (" + game.getCurrentPlayer().getSymbol() + ")");

            if (game.getCurrentPlayer().getType() == PlayerType.HUMAN) {
                System.out.print("Your move (row col): ");
                int row = scanner.nextInt();
                int col = scanner.nextInt();

                Position pos = new Position(row, col);

                if (!game.makeMove(pos)) {
                    System.out.println("Invalid move! Try again.");
                    continue;
                }

            } else {
                System.out.println("Computer is thinking...");
                Position computerPos = game.makeComputerMove();
                System.out.println("Computer played at: " + computerPos);
            }

            GameStatus status = game.getStatus();
            if (status != GameStatus.IN_PROGRESS) {
                System.out.println(game.getBoard());

                switch (status) {
                    case PLAYER_X_WINS:
                        System.out.println("🎉 Player X (YOU) win!");
                        break;
                    case PLAYER_O_WINS:
                        System.out.println("🤖 Computer wins!");
                        break;
                    case DRAW:
                        System.out.println("It's a draw!");
                        break;
                    default:
                        break;
                }
            }
        }

        scanner.close();
    }
}
