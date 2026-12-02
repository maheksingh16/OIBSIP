
package com.mahek.guessit;

import java.util.Random;
import java.util.Scanner;
import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        // Overall score tracking
        int totalRounds = 0;
        int wins = 0;
        int losses = 0;

        boolean playAgain = true;

        System.out.println("================================");
        System.out.println("          GUESS IT!");
        System.out.println("     THE NUMBER CHALLENGE");
        System.out.println("================================");

        System.out.println("Welcome to our game!");

        // Main loop for multiple rounds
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

            // Difficulty settings
            int maxNumber;
            int maxAttempts;
            String difficulty;

            switch (choice) {

                case 1:
                    difficulty = "Easy";
                    maxNumber = 50;
                    maxAttempts = 10;
                    break;

                case 2:
                    difficulty = "Medium";
                    maxNumber = 100;
                    maxAttempts = 7;
                    break;

                default:
                    difficulty = "Hard";
                    maxNumber = 200;
                    maxAttempts = 5;
                    break;
            }

            System.out.println("\nDifficulty: " + difficulty);
            System.out.println("Guess a number between 1 and " + maxNumber);
            System.out.println("You have " + maxAttempts + " attempts.");

            // Generate random number
            int secretNumber = random.nextInt(maxNumber) + 1;

            // Round settings
            int attempts = 0;
            boolean guessedCorrectly = false;

            // Create a new guess history for this round
            ArrayList<String> guessHistory = new ArrayList<>();

            // Main guessing loop
            while (attempts < maxAttempts && !guessedCorrectly) {

                System.out.println("\nAttempt " + (attempts + 1)
                        + " of " + maxAttempts);

                int guess = getValidNumber(
                        scanner,
                        "Enter your guess (1-" + maxNumber + "): ",
                        1,
                        maxNumber
                );

                attempts++;

                // Compare user's guess
                if (guess > secretNumber) {

                    System.out.println("Too High! Try a smaller number.");

                    guessHistory.add(guess + " - Too High!");

                } else if (guess < secretNumber) {

                    System.out.println("Too Low! Try a bigger number.");

                    guessHistory.add(guess + " - Too Low!");

                } else {

                    System.out.println("Correct! Congratulations!");

                    guessHistory.add(guess + " - Correct!");

                    guessedCorrectly = true;
                }
            }

            // Update scores
            if (guessedCorrectly) {

                wins++;

                System.out.println("\nYOU WON!");
                System.out.println("Attempts used: " + attempts);

            } else {

                losses++;

                System.out.println("\nYOU LOST!");
                System.out.println("The secret number was: " + secretNumber);
            }

            // Round summary
            System.out.println("\n========== ROUND SUMMARY ==========");
            System.out.println("Round Number: " + totalRounds);
            System.out.println("Difficulty: " + difficulty);

            if (guessedCorrectly) {

                System.out.println("Result: Won");
                System.out.println("Guessed in " + attempts + " attempts.");

            } else {

                System.out.println("Result: Lost");
                System.out.println("Attempts used: " + attempts);
            }

            // Display guess history
            System.out.println("\n========== GUESS HISTORY ==========");

            for (String history : guessHistory) {

                System.out.println(history);
            }

            // Current scoreboard
            System.out.println("\n========== SCOREBOARD ==========");
            System.out.println("Total Rounds: " + totalRounds);
            System.out.println("Rounds Won: " + wins);
            System.out.println("Rounds Lost: " + losses);

            // Play again option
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

        System.out.println("\nThank you for playing GUESS IT!");
        System.out.println("See you again!");

        scanner.close();
    }

    // Method for input validation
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
