
package com.mahek.guessit;

import java.util.Random;
import java.util.ArrayList;

public class GameEngine {

    // Store game information
    private Difficulty difficulty;
    private int secretNumber;
    private int attempts;
    private boolean guessedCorrectly;

    // Store previous guesses
    private ArrayList<String> guessHistory;

    // Constructor
    public GameEngine(Difficulty difficulty) {

        this.difficulty = difficulty;

        Random random = new Random();

        secretNumber = random.nextInt(difficulty.getMaxNumber()) + 1;

        attempts = 0;
        guessedCorrectly = false;

        guessHistory = new ArrayList<>();
    }

    // Check the user's guess
    public String submitGuess(int guess) {

        if (isGameOver()) {
            return "This round is already over!";
        }

        if (guess < 1 || guess > difficulty.getMaxNumber()) {
            return "Invalid guess! Please enter a number within the allowed range.";
        }

        attempts++;

        String result;
        String historyEntry;

        if (guess > secretNumber) {

            result = "Too High! Try a smaller number.";
            historyEntry = guess + " - Too High!";

        } else if (guess < secretNumber) {

            result = "Too Low! Try a bigger number.";
            historyEntry = guess + " - Too Low!";

        } else {

            result = "Correct! Congratulations!";
            historyEntry = guess + " - Correct!";

            guessedCorrectly = true;
        }

        guessHistory.add(historyEntry);

        return result;
    }

    // Check whether the game has ended
    public boolean isGameOver() {

        return guessedCorrectly || attempts >= difficulty.getMaxAttempts();
    }

    // Getters

    public boolean isGuessedCorrectly() {
        return guessedCorrectly;
    }

    public int getAttempts() {
        return attempts;
    }

    public int getMaxAttempts() {
        return difficulty.getMaxAttempts();
    }

    public int getMaxNumber() {
        return difficulty.getMaxNumber();
    }

    public String getDifficultyName() {
        return difficulty.getName();
    }

    public int getSecretNumber() {
        return secretNumber;
    }

    public ArrayList<String> getGuessHistory() {
        return new ArrayList<>(guessHistory);
    }
}
