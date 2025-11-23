package com.gomoku.game;

/**
 * Represents a player in the Go-Moku game.
 * A player can be either human or computer.
 */
public class Player {
    
    private final String name;
    private final PlayerType type;
    private final char symbol;
    
    /**
     * Creates a new player with the specified name, type, and symbol.
     * 
     * @param name the name of the player
     * @param type the type of the player (HUMAN or COMPUTER)
     * @param symbol the symbol used by the player on the board ('X' or 'O')
     */
    public Player(String name, PlayerType type, char symbol) {
        this.name = name;
        this.type = type;
        this.symbol = symbol;
    }
    
    /**
     * Gets the name of the player.
     * 
     * @return the player's name
     */
    public String getName() {
        return name;
    }
    
    /**
     * Gets the type of the player.
     * 
     * @return the player's type
     */
    public PlayerType getType() {
        return type;
    }
    
    /**
     * Gets the symbol used by the player.
     * 
     * @return the player's symbol
     */
    public char getSymbol() {
        return symbol;
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        
        Player player = (Player) obj;
        return symbol == player.symbol && 
               name.equals(player.name) && 
               type == player.type;
    }
    
    @Override
    public int hashCode() {
        int result = name.hashCode();
        result = 31 * result + type.hashCode();
        result = 31 * result + (int) symbol;
        return result;
    }
    
    @Override
    public String toString() {
        return "Player{name='" + name + "', type=" + type + ", symbol=" + symbol + '}';
    }
}