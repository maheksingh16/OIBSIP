
package com.mahek.guessit;

public class RoundResult {

    // Round information
    private int roundNumber;
    private String difficulty;
    private boolean won;
    private int attemptsUsed;

    // Constructor
    public RoundResult(int roundNumber, String difficulty,
                       boolean won, int attemptsUsed) {

        this.roundNumber = roundNumber;
        this.difficulty = difficulty;
        this.won = won;
        this.attemptsUsed = attemptsUsed;
    }

    // Getters

    public int getRoundNumber() {
        return roundNumber;
    }

    public String getDifficulty() {
        return difficulty;
    }

    public boolean isWon() {
        return won;
    }

    public int getAttemptsUsed() {
        return attemptsUsed;
    }

    // Get result as text
    public String getResult() {

        if (won) {
            return "Won";
        } else {
            return "Lost";
        }
    }
}
