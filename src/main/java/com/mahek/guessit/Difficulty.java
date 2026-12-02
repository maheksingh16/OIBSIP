
package com.mahek.guessit;

public class Difficulty {

    // Variables
    private String name;
    private int maxNumber;
    private int maxAttempts;

    // Constructor
    public Difficulty(String name, int maxNumber, int maxAttempts) {

        this.name = name;
        this.maxNumber = maxNumber;
        this.maxAttempts = maxAttempts;

    }

    // Getters
    public String getName() {
        return name;
    }

    public int getMaxNumber() {
        return maxNumber;
    }

    public int getMaxAttempts() {
        return maxAttempts;
    }
}
