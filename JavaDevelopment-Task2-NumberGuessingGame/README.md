#GUESS IT! – The Number Challenge

**A Retro Pixel-Art Number Guessing Game built with Java Swing**

Developed as part of the **OIBSIP Java Development Internship – Task 2: Number Guessing Game**.

GUESS IT! is an interactive desktop game where players challenge themselves to find a randomly generated secret number within a limited number of attempts. The application features a retro 8-bit pixel-art theme, multiple difficulty levels, interactive feedback, guess history and score tracking.

## Features

- **Retro Pixel-Art Interface:** Custom-designed welcome screen, main menu and pixel-style buttons.
- **Interactive Main Menu:** Play, How to Play and Exit options.
- **Three Difficulty Levels:**
  - Easy: Number range 1–50 with 10 attempts.
  - Medium: Number range 1–100 with 7 attempts.
  - Hard: Number range 1–200 with 5 attempts.
- **Random Number Generation:** Generates a new secret number for every round.
- **Interactive Guessing:** Enter guesses through the desktop application's input field.
- **Instant Feedback:** Displays Too High, Too Low or Correct messages.
- **Attempt Tracking:** Tracks attempts and displays progress through a progress bar.
- **Input Validation:** Handles empty, non-numeric and out-of-range inputs.
- **Guess History:** Maintains a record of previous guesses and their results.
- **Score Tracking:** Tracks total rounds played, wins and losses.
- **Multiple Rounds:** Allows players to start new rounds without restarting the application.
- **Game Results:** Displays winning and losing messages and reveals the secret number after a loss.

## Technologies Used

| Technology | Purpose |
|---|---|
| Java 21 | Core programming language |
| Java Swing | Desktop graphical user interface |
| Java AWT | Graphics and interface components |
| Graphics2D | Custom pixel-art graphics |
| Apache Maven | Project and build management |
| IntelliJ IDEA | Development environment |

### Java Concepts Implemented

- Object-Oriented Programming (OOP)
- Classes and Objects
- Constructors
- Encapsulation
- Methods and Getters
- Random Number Generation
- Conditional Statements
- Loops
- ArrayList
- Event Handling using ActionListener
- Swing components and CardLayout

##  Project Structure

```text
JavaDevelopment-Task2-NumberGuessingGame/
│
├── src/
│   └── main/
│       ├── java/
│       │   ├── Main.java
│       │   └── com/mahek/guessit/
│       │       ├── GameFrame.java
│       │       ├── GameEngine.java
│       │       ├── Difficulty.java
│       │       ├── RoundResult.java
│       │       ├── PixelArtPanel.java
│       │       ├── PixelButton.java
│       │       ├── WelcomeScreen.java
│       │       └── MenuScreen.java
│       │
│       └── resources/
│
├── screenshots/
│
├── pom.xml
└── README.md
```

## How to Play

1. Launch the application.
2. Click **START GAME** on the welcome screen.
3. Select **PLAY** from the main menu.
4. Choose your preferred difficulty level.
5. Click **START GAME** to begin the round.
6. Enter a number within the displayed range.
7. Click **SUBMIT GUESS** to check your answer.
8. Follow the hints:
   - **Too High:** Try a smaller number.
   - **Too Low:** Try a bigger number.
   - **Correct:** Congratulations, you won!
9. Complete the round and view your guess history and score.
10. Select another difficulty and play again.

## ⚙️ Installation and Setup

### Prerequisites

- Java Development Kit (JDK) 21 or later.
- IntelliJ IDEA or another Java-compatible IDE.
- Apache Maven.

### Steps to Run

1. Clone the OIBSIP repository:

   ```bash
   git clone https://github.com/maheksingh16/OIBSIP.git
   ```

2. Open the project folder:

   ```text
   JavaDevelopment-Task2-NumberGuessingGame
   ```

3. Open the project in IntelliJ IDEA.

4. Allow Maven to load the project dependencies and configuration.

5. Navigate to `Main.java`.

6. Run the `main()` method.

7. The GUESS IT! desktop application will launch.

## 📸 Application Screenshots

The following screenshots demonstrate the different application screens.

Add your actual application screenshots to the `screenshots/` directory.

| Screen | Description |
|---|---|
| Welcome Screen | Retro pixel-art opening screen |
| Main Menu | Play, How to Play and Exit options |
| Gameplay Screen | Difficulty selection and number guessing |
| Guess History | Previous guesses and feedback |
| Game Result | Winning or losing result |

##  Internship Information

- **Organization:** OIBSIP
- **Track:** Java Development
- **Task:** Task 2 – Number Guessing Game
- **Project Name:** GUESS IT! – The Number Challenge
- **Category:** Desktop Application Development

## 👩‍💻 Author

**Mahek Singh**

GitHub: [@maheksingh16](https://github.com/maheksingh16)

---

*Built with Java, creativity and a little bit of luck! 💜*
