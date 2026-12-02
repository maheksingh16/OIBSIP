
package com.mahek.guessit;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.util.ArrayList;

public class GameFrame extends JFrame {

    // Pixel-art colour palette
    private final Color BACKGROUND = new Color(76, 29, 123);
    private final Color CARD = new Color(91, 42, 139);
    private final Color CARD_LIGHT = new Color(55, 31, 95);

    private final Color PINK = new Color(239, 112, 198);
    private final Color PURPLE = new Color(132, 73, 190);
    private final Color YELLOW = new Color(255, 224, 91);
    private final Color CYAN = new Color(115, 224, 240);
    private final Color GREEN = new Color(94, 211, 131);
    private final Color RED = new Color(255, 111, 135);
    private final Color WHITE = new Color(255, 246, 255);

    // Screen navigation
    private CardLayout screenLayout;
    private JPanel screenCards;

    // Game objects
    private GameEngine game;

    private ArrayList<RoundResult> roundHistory = new ArrayList<>();

    // Score tracking
    private int wins = 0;
    private int losses = 0;
    private int totalRounds = 0;

    private boolean roundRecorded = false;

    // GUI components
    private JComboBox<String> difficultyBox;

    private JTextField guessField;

    private PixelButton guessButton;
    private PixelButton nextRoundButton;

    private JLabel feedbackLabel;
    private JLabel roundLabel;
    private JLabel rangeLabel;
    private JLabel historyCountLabel;

    private JLabel roundsValue;
    private JLabel winsValue;
    private JLabel lossesValue;

    private JLabel attemptsLabel;

    private JProgressBar attemptsProgress;

    private DefaultListModel<String> historyModel;
    private JList<String> historyList;


    // ==========================================
    // CONSTRUCTOR
    // ==========================================

    public GameFrame() {

        setTitle("GUESS IT! - The Number Challenge");

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setSize(1100, 720);

        setMinimumSize(new Dimension(850, 620));

        setLocationRelativeTo(null);

        // Create CardLayout
        screenLayout = new CardLayout();

        screenCards = new JPanel(screenLayout);

        // Welcome screen
        screenCards.add(
                new WelcomeScreen(
                        () -> screenLayout.show(screenCards, "menu")
                ),
                "welcome"
        );

        // Main menu screen
        screenCards.add(
                new MenuScreen(
                        this::openGame,
                        this::showHowToPlay,
                        this::confirmExit
                ),
                "menu"
        );

        // Gameplay screen
        screenCards.add(
                createMainPanel(),
                "game"
        );

        setContentPane(screenCards);

        // IMPORTANT: Connect all game buttons
        guessButton.addActionListener(e -> submitGuess());

        guessField.addActionListener(e -> submitGuess());

        nextRoundButton.addActionListener(e -> startNewRound());

        // Show welcome screen
        screenLayout.show(screenCards, "welcome");
    }


    // ==========================================
    // SCREEN NAVIGATION
    // ==========================================

    // Open game screen WITHOUT automatically starting a round
    private void openGame() {

        screenLayout.show(screenCards, "game");

        prepareGameScreen();
    }

    // Prepare screen before starting a round
    private void prepareGameScreen() {

        game = null;

        roundRecorded = false;

        // Allow difficulty selection
        difficultyBox.setEnabled(true);

        // Disable guessing until game starts
        guessField.setText("");

        guessField.setEnabled(false);

        guessButton.setEnabled(false);

        // Enable Start Game button
        nextRoundButton.setEnabled(true);

        nextRoundButton.setText("START GAME");

        // Reset display
        roundLabel.setText("READY TO PLAY");

        rangeLabel.setText("SELECT YOUR DIFFICULTY");

        feedbackLabel.setText("CHOOSE A DIFFICULTY TO BEGIN!");

        feedbackLabel.setForeground(YELLOW);

        // Reset attempts display
        attemptsLabel.setText("ATTEMPTS: 0 / 0");

        attemptsProgress.setMaximum(10);

        attemptsProgress.setValue(0);

        attemptsProgress.setString("WAITING TO START");

        // Clear old history
        historyModel.clear();

        historyCountLabel.setText("0 guesses");
    }

    // Return to menu
    private void returnToMenu() {

        if (game != null && !game.isGameOver()) {

            int choice = JOptionPane.showConfirmDialog(
                    this,
                    "Your current round will be lost.\nDo you want to return to the menu?",
                    "RETURN TO MENU",
                    JOptionPane.YES_NO_OPTION
            );

            if (choice != JOptionPane.YES_OPTION) {
                return;
            }
        }

        game = null;

        screenLayout.show(screenCards, "menu");
    }

    // How to play
    private void showHowToPlay() {

        JOptionPane.showMessageDialog(
                this,

                "WELCOME TO GUESS IT!\n\n"
                        + "1. Select your difficulty.\n"
                        + "2. Click START GAME.\n"
                        + "3. Enter your guess.\n"
                        + "4. Follow the Too High / Too Low hints.\n"
                        + "5. Find the secret number before attempts run out!\n\n"
                        + "EASY: 1-50, 10 attempts\n"
                        + "MEDIUM: 1-100, 7 attempts\n"
                        + "HARD: 1-200, 5 attempts",

                "HOW TO PLAY",

                JOptionPane.INFORMATION_MESSAGE
        );
    }

    // Exit confirmation
    private void confirmExit() {

        int choice = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to exit GUESS IT?",
                "EXIT GAME",
                JOptionPane.YES_NO_OPTION
        );

        if (choice == JOptionPane.YES_OPTION) {
            dispose();
        }
    }


    // ==========================================
    // GAME SCREEN DESIGN
    // ==========================================

    private JPanel createMainPanel() {

        JPanel root = new JPanel(new BorderLayout(18, 18));

        root.setBackground(BACKGROUND);

        root.setBorder(new EmptyBorder(22, 25, 22, 25));

        root.add(createTopPanel(), BorderLayout.NORTH);

        root.add(createCenterPanel(), BorderLayout.CENTER);

        return root;
    }

    // Header and scoreboard
    private JPanel createTopPanel() {

        JPanel top = new JPanel(new BorderLayout(0, 18));

        top.setOpaque(false);

        JPanel header = new JPanel(new BorderLayout());

        header.setOpaque(false);

        JPanel titlePanel = new JPanel();

        titlePanel.setLayout(new BoxLayout(titlePanel, BoxLayout.Y_AXIS));

        titlePanel.setOpaque(false);

        JLabel title = new JLabel("GUESS IT!");

        title.setFont(new Font(Font.MONOSPACED, Font.BOLD, 32));

        title.setForeground(YELLOW);

        JLabel subtitle = new JLabel("THE NUMBER CHALLENGE");

        subtitle.setFont(new Font(Font.MONOSPACED, Font.BOLD, 11));

        subtitle.setForeground(CYAN);

        titlePanel.add(title);

        titlePanel.add(Box.createVerticalStrut(5));

        titlePanel.add(subtitle);

        JPanel headerActions = new JPanel(
                new FlowLayout(FlowLayout.RIGHT)
        );

        headerActions.setOpaque(false);

        JLabel edition = new JLabel("8-BIT ARCADE EDITION");

        edition.setFont(new Font(Font.MONOSPACED, Font.BOLD, 10));

        edition.setForeground(WHITE);

        PixelButton menuButton = new PixelButton("MENU", PURPLE);

        menuButton.setPreferredSize(new Dimension(110, 42));

        menuButton.addActionListener(e -> returnToMenu());

        headerActions.add(edition);

        headerActions.add(menuButton);

        header.add(titlePanel, BorderLayout.WEST);

        header.add(headerActions, BorderLayout.EAST);

        // Scoreboard
        JPanel stats = new JPanel(new GridLayout(1, 3, 12, 0));

        stats.setOpaque(false);

        roundsValue = new JLabel("0");

        winsValue = new JLabel("0");

        lossesValue = new JLabel("0");

        stats.add(createStatCard("ROUNDS PLAYED", roundsValue));

        stats.add(createStatCard("TOTAL WINS", winsValue));

        stats.add(createStatCard("TOTAL LOSSES", lossesValue));

        top.add(header, BorderLayout.NORTH);

        top.add(stats, BorderLayout.CENTER);

        return top;
    }

    private JPanel createStatCard(String heading, JLabel value) {

        JPanel card = createCard();

        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));

        JLabel title = new JLabel(heading);

        title.setForeground(CYAN);

        title.setFont(new Font(Font.MONOSPACED, Font.BOLD, 11));

        value.setForeground(YELLOW);

        value.setFont(new Font(Font.MONOSPACED, Font.BOLD, 27));

        card.add(title);

        card.add(Box.createVerticalStrut(9));

        card.add(value);

        return card;
    }

    private JPanel createCenterPanel() {

        JPanel center = new JPanel(new GridLayout(1, 2, 18, 0));

        center.setOpaque(false);

        center.add(createGamePanel());

        center.add(createHistoryPanel());

        return center;
    }


    // ==========================================
    // GUESSING PANEL
    // ==========================================

    private JPanel createGamePanel() {

        JPanel panel = createCard();

        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        JLabel difficultyTitle = createLabel(
                "SELECT DIFFICULTY", 13, true, YELLOW
        );

        difficultyBox = new JComboBox<>(
                new String[]{"Easy", "Medium", "Hard"}
        );

        difficultyBox.setSelectedItem("Medium");

        difficultyBox.setFont(
                new Font(Font.MONOSPACED, Font.BOLD, 13)
        );

        difficultyBox.setBackground(CARD_LIGHT);

        difficultyBox.setForeground(WHITE);

        difficultyBox.setMaximumSize(
                new Dimension(Integer.MAX_VALUE, 43)
        );

        // Round information
        roundLabel = createLabel(
                "READY TO PLAY", 20, true, WHITE
        );

        rangeLabel = createLabel(
                "SELECT YOUR DIFFICULTY", 12, false, CYAN
        );

        // Guess input
        JLabel guessTitle = createLabel(
                "ENTER YOUR GUESS", 12, true, YELLOW
        );

        guessField = new JTextField();

        guessField.setFont(
                new Font(Font.MONOSPACED, Font.BOLD, 26)
        );

        guessField.setHorizontalAlignment(JTextField.CENTER);

        guessField.setForeground(WHITE);

        guessField.setBackground(CARD_LIGHT);

        guessField.setCaretColor(YELLOW);

        guessField.setBorder(
                BorderFactory.createCompoundBorder(
                        new LineBorder(PINK, 2),
                        new EmptyBorder(10, 10, 10, 10)
                )
        );

        guessField.setMaximumSize(
                new Dimension(Integer.MAX_VALUE, 65)
        );

        // Guess button
        guessButton = new PixelButton("SUBMIT GUESS", PINK);

        guessButton.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Feedback
        feedbackLabel = createLabel(
                "CHOOSE YOUR DIFFICULTY!", 13, true, WHITE
        );

        feedbackLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Attempt progress
        attemptsLabel = createLabel(
                "ATTEMPTS: 0 / 0", 11, true, CYAN
        );

        attemptsProgress = new JProgressBar(0, 10);

        attemptsProgress.setValue(0);

        attemptsProgress.setStringPainted(true);

        attemptsProgress.setString("WAITING TO START");

        attemptsProgress.setForeground(YELLOW);

        attemptsProgress.setBackground(CARD_LIGHT);

        attemptsProgress.setBorder(new LineBorder(PINK, 2));

        attemptsProgress.setMaximumSize(
                new Dimension(Integer.MAX_VALUE, 22)
        );

        // Start or replay button
        nextRoundButton = new PixelButton("START GAME", GREEN);

        nextRoundButton.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Initial state
        guessField.setEnabled(false);

        guessButton.setEnabled(false);

        difficultyBox.setEnabled(true);

        nextRoundButton.setEnabled(true);

        // Add components
        panel.add(difficultyTitle);

        panel.add(Box.createVerticalStrut(9));

        panel.add(difficultyBox);

        panel.add(Box.createVerticalStrut(22));

        panel.add(roundLabel);

        panel.add(Box.createVerticalStrut(7));

        panel.add(rangeLabel);

        panel.add(Box.createVerticalStrut(27));

        panel.add(guessTitle);

        panel.add(Box.createVerticalStrut(10));

        panel.add(guessField);

        panel.add(Box.createVerticalStrut(14));

        panel.add(guessButton);

        panel.add(Box.createVerticalStrut(22));

        panel.add(feedbackLabel);

        panel.add(Box.createVerticalStrut(24));

        panel.add(attemptsLabel);

        panel.add(Box.createVerticalStrut(9));

        panel.add(attemptsProgress);

        panel.add(Box.createVerticalGlue());

        panel.add(nextRoundButton);

        return panel;
    }


    // ==========================================
    // GUESS HISTORY PANEL
    // ==========================================

    private JPanel createHistoryPanel() {

        JPanel panel = createCard();

        panel.setLayout(new BorderLayout(0, 14));

        JPanel heading = new JPanel(new BorderLayout());

        heading.setOpaque(false);

        JLabel title = createLabel(
                "GUESS HISTORY", 16, true, YELLOW
        );

        historyCountLabel = createLabel(
                "0 guesses", 11, false, CYAN
        );

        heading.add(title, BorderLayout.WEST);

        heading.add(historyCountLabel, BorderLayout.EAST);

        historyModel = new DefaultListModel<>();

        historyList = new JList<>(historyModel);

        historyList.setBackground(CARD_LIGHT);

        historyList.setForeground(WHITE);

        historyList.setFont(
                new Font(Font.MONOSPACED, Font.BOLD, 13)
        );

        historyList.setFixedCellHeight(45);

        JScrollPane scrollPane = new JScrollPane(historyList);

        scrollPane.setBorder(new LineBorder(PINK, 2));

        scrollPane.getViewport().setBackground(CARD_LIGHT);

        panel.add(heading, BorderLayout.NORTH);

        panel.add(scrollPane, BorderLayout.CENTER);

        return panel;
    }


    // ==========================================
    // REUSABLE COMPONENTS
    // ==========================================

    private JPanel createCard() {

        JPanel panel = new JPanel();

        panel.setBackground(CARD);

        panel.setBorder(
                BorderFactory.createCompoundBorder(
                        new LineBorder(PINK, 2),
                        new EmptyBorder(20, 20, 20, 20)
                )
        );

        return panel;
    }

    private JLabel createLabel(
            String text,
            int size,
            boolean bold,
            Color color) {

        JLabel label = new JLabel(text);

        label.setFont(
                new Font(
                        Font.MONOSPACED,
                        bold ? Font.BOLD : Font.PLAIN,
                        size
                )
        );

        label.setForeground(color);

        return label;
    }


    // ==========================================
    // START A NEW ROUND
    // ==========================================

    private void startNewRound() {

        // Prevent starting another round during an active game
        if (game != null && !game.isGameOver()) {
            return;
        }

        String selected = (String) difficultyBox.getSelectedItem();

        Difficulty selectedDifficulty;

        switch (selected) {

            case "Easy":
                selectedDifficulty = new Difficulty("Easy", 50, 10);
                break;

            case "Hard":
                selectedDifficulty = new Difficulty("Hard", 200, 5);
                break;

            default:
                selectedDifficulty = new Difficulty("Medium", 100, 7);
        }

        // Create new game
        game = new GameEngine(selectedDifficulty);

        roundRecorded = false;

        totalRounds++;

        // Update round details
        roundLabel.setText(
                "ROUND " + totalRounds + " - "
                        + game.getDifficultyName().toUpperCase()
        );

        rangeLabel.setText(
                "GUESS BETWEEN 1 AND " + game.getMaxNumber()
        );

        // Reset attempts
        attemptsProgress.setMaximum(game.getMaxAttempts());

        attemptsProgress.setValue(0);

        attemptsProgress.setString(
                "0 / " + game.getMaxAttempts()
        );

        attemptsLabel.setText(
                "ATTEMPTS: 0 / " + game.getMaxAttempts()
        );

        // Reset history
        historyModel.clear();

        historyCountLabel.setText("0 guesses");

        // Enable input and submit button
        guessField.setText("");

        guessField.setEnabled(true);

        guessButton.setEnabled(true);

        // Lock difficulty while game is active
        difficultyBox.setEnabled(false);

        // Disable start button until round ends
        nextRoundButton.setEnabled(false);

        nextRoundButton.setText("ROUND IN PROGRESS");

        feedbackLabel.setText("GOOD LUCK, PLAYER!");

        feedbackLabel.setForeground(CYAN);

        guessField.requestFocusInWindow();
    }


    // ==========================================
    // SUBMIT GUESS
    // ==========================================

    private void submitGuess() {

        // Check game state
        if (game == null || game.isGameOver()) {
            return;
        }

        String input = guessField.getText().trim();

        // Empty input
        if (input.isEmpty()) {

            feedbackLabel.setText("ENTER A NUMBER!");

            feedbackLabel.setForeground(YELLOW);

            return;
        }

        int guess;

        // Numeric validation
        try {

            guess = Integer.parseInt(input);

        } catch (NumberFormatException e) {

            feedbackLabel.setText("INVALID NUMBER!");

            feedbackLabel.setForeground(YELLOW);

            guessField.selectAll();

            guessField.requestFocusInWindow();

            return;
        }

        // Range validation
        if (guess < 1 || guess > game.getMaxNumber()) {

            feedbackLabel.setText(
                    "ENTER BETWEEN 1 AND " + game.getMaxNumber()
            );

            feedbackLabel.setForeground(YELLOW);

            guessField.selectAll();

            guessField.requestFocusInWindow();

            return;
        }

        // Send guess to game engine
        String result = game.submitGuess(guess);

        feedbackLabel.setText(result);

        if (game.isGuessedCorrectly()) {

            feedbackLabel.setForeground(GREEN);

        } else if (result.startsWith("Too High")) {

            feedbackLabel.setForeground(RED);

        } else {

            feedbackLabel.setForeground(YELLOW);
        }

        // Update guess history
        ArrayList<String> history = game.getGuessHistory();

        String latestGuess = history.get(history.size() - 1);

        historyModel.addElement(
                String.format(
                        "%02d | %s",
                        game.getAttempts(),
                        latestGuess
                )
        );

        historyCountLabel.setText(
                history.size() + " guesses"
        );

        // Update attempts
        attemptsProgress.setValue(game.getAttempts());

        attemptsProgress.setString(
                game.getAttempts() + " / " + game.getMaxAttempts()
        );

        attemptsLabel.setText(
                "ATTEMPTS: " + game.getAttempts()
                        + " / " + game.getMaxAttempts()
        );

        guessField.setText("");

        // Check round status
        if (game.isGameOver()) {

            finishRound();

        } else {

            guessField.requestFocusInWindow();
        }
    }


    // ==========================================
    // FINISH ROUND
    // ==========================================

    private void finishRound() {

        if (roundRecorded) {
            return;
        }

        roundRecorded = true;

        boolean won = game.isGuessedCorrectly();

        // Update score
        if (won) {

            wins++;

            feedbackLabel.setText(
                    "YOU WON! GUESSED IN " + game.getAttempts() + " ATTEMPTS!"
            );

            feedbackLabel.setForeground(GREEN);

        } else {

            losses++;

            feedbackLabel.setText(
                    "GAME OVER! NUMBER: " + game.getSecretNumber()
            );

            feedbackLabel.setForeground(RED);
        }

        // Store round result
        RoundResult result = new RoundResult(
                totalRounds,
                game.getDifficultyName(),
                won,
                game.getAttempts()
        );

        roundHistory.add(result);

        // Update scoreboard
        roundsValue.setText(String.valueOf(roundHistory.size()));

        winsValue.setText(String.valueOf(wins));

        lossesValue.setText(String.valueOf(losses));

        // Disable guessing controls
        guessField.setEnabled(false);

        guessButton.setEnabled(false);

        // Allow difficulty change for next round
        difficultyBox.setEnabled(true);

        // Enable replay
        nextRoundButton.setEnabled(true);

        nextRoundButton.setText("PLAY AGAIN");
    }
}
