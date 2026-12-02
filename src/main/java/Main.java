
package com.mahek.guessit;

import java.util.Scanner;
import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Overall score tracking
        int totalRounds = 0;
        int wins = 0;
        int losses = 0;

        boolean playAgain = true;

        // Store all round results
        ArrayList<RoundResult> roundHistory = new ArrayList<>();

        System.out.println("================================");
        System.out.println("          GUESS IT!");
        System.out.println("     THE NUMBER CHALLENGE");
        System.out.println("================================");

        System.out.println("Welcome to our game!");

        // Multiple round loop
        while (playAgain) {

            totalRounds++;

            System.out.println("\n========== ROUND " + totalRounds + " ==========");

            // Difficulty selection
            System.out.println("\n========== SELECT DIFFICULTY ==========");
            System.out.println("1. Easy   (1-50, 10 attempts)");
            System.out.println("2. Medium (1-100, 7 attempts)");
            System.out.println("3. Hard   (1-200, 5 attempts)");

            int choice = getValidNumber(
                    scanner, "Enter your choice (1-3): ", 1, 3
            );

            // Create Difficulty object
            Difficulty selectedDifficulty;

            switch (choice) {

                case 1:
                    selectedDifficulty = new Difficulty("Easy", 50, 10);
                    break;

                case 2:
                    selectedDifficulty = new Difficulty("Medium", 100, 7);
                    break;

                case 3:
                    selectedDifficulty = new Difficulty("Hard", 200, 5);
                    break;

                default:
                    throw new IllegalArgumentException("Invalid difficulty");
            }

            // Create GameEngine object
            GameEngine game = new GameEngine(selectedDifficulty);

            System.out.println("\nDifficulty: " + game.getDifficultyName());
            System.out.println("Guess a number between 1 and " + game.getMaxNumber());
            System.out.println("You have " + game.getMaxAttempts() + " attempts.");

            // Guessing loop
            while (!game.isGameOver()) {

                System.out.println("\nAttempt " + (game.getAttempts() + 1)
                        + " of " + game.getMaxAttempts());

                int guess = getValidNumber(
                        scanner,
                        "Enter your guess (1-" + game.getMaxNumber() + "): ",
                        1,
                        game.getMaxNumber()
                );

                String result = game.submitGuess(guess);

                System.out.println(result);
            }

            // Check final result
            boolean won = game.isGuessedCorrectly();

            if (won) {

                wins++;

                System.out.println("\n========== YOU WON! ==========");
                System.out.println("Attempts used: " + game.getAttempts());

            } else {

                losses++;

                System.out.println("\n========== YOU LOST! ==========");
                System.out.println("The secret number was: " + game.getSecretNumber());
            }

            // Create RoundResult object
            RoundResult roundResult = new RoundResult(
                    totalRounds,
                    game.getDifficultyName(),
                    won,
                    game.getAttempts()
            );

            // Store round result
            roundHistory.add(roundResult);

            // Round summary
            System.out.println("\n========== ROUND SUMMARY ==========");
            System.out.println("Round Number: " + roundResult.getRoundNumber());
            System.out.println("Difficulty: " + roundResult.getDifficulty());
            System.out.println("Result: " + roundResult.getResult());
            System.out.println("Attempts Used: " + roundResult.getAttemptsUsed());

            // Guess history
            System.out.println("\n========== GUESS HISTORY ==========");

            for (String history : game.getGuessHistory()) {
                System.out.println(history);
            }

            // Current scoreboard
            System.out.println("\n========== SCOREBOARD ==========");
            System.out.println("Total Rounds: " + totalRounds);
            System.out.println("Rounds Won: " + wins);
            System.out.println("Rounds Lost: " + losses);

            // Play again
            System.out.print("\nDo you want to play again? (yes/no): ");

            String response = scanner.next();

            while (!response.equalsIgnoreCase("yes")
                    && !response.equalsIgnoreCase("no")
                    && !response.equalsIgnoreCase("y")
                    && !response.equalsIgnoreCase("n")) {

                System.out.println("Invalid choice! Please enter yes or no.");
                System.out.print("Play again? (yes/no): ");

                response = scanner.next();
            }

            playAgain = response.equalsIgnoreCase("yes")
                    || response.equalsIgnoreCase("y");
        }

        // Final game summary
        System.out.println("\n================================");
        System.out.println("       FINAL GAME SUMMARY");
        System.out.println("================================");

        System.out.println("Total Rounds Played: " + totalRounds);
        System.out.println("Total Wins: " + wins);
        System.out.println("Total Losses: " + losses);

        // Display complete round history
        System.out.println("\n========== COMPLETE ROUND HISTORY ==========");

        for (RoundResult result : roundHistory) {

            System.out.println(
                    "Round " + result.getRoundNumber()
                            + " | Difficulty: " + result.getDifficulty()
                            + " | Result: " + result.getResult()
                            + " | Attempts: " + result.getAttemptsUsed()
            );
        }

        System.out.println("\nThank you for playing GUESS IT!");
        System.out.println("See you again!");

        scanner.close();
    }

    // Input validation method
    public static int getValidNumber(
            Scanner scanner,
            String message,
            int min,
            int max) {

        while (true) {

            System.out.print(message);

            if (scanner.hasNextInt()) {

                int number = scanner.nextInt();

                if (number >= min && number <= max) {

                    return number;

                } else {

                    System.out.println("Invalid range! Enter a number between "
                            + min + " and " + max);
                }

            } else {

                System.out.println("Invalid input! Please enter a number.");
                scanner.next();
            }
        }
    }
}
