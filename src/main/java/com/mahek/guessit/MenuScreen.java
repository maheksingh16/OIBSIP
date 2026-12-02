
package com.mahek.guessit;

import java.awt.*;

public class MenuScreen extends PixelArtPanel {

    private final PixelButton playButton;
    private final PixelButton howToPlayButton;
    private final PixelButton exitButton;

    public MenuScreen(
            Runnable onPlay,
            Runnable onHowToPlay,
            Runnable onExit) {

        setLayout(null);

        playButton = new PixelButton(
                "PLAY",
                new Color(225, 67, 155)
        );

        howToPlayButton = new PixelButton(
                "HOW TO PLAY",
                new Color(76, 161, 118)
        );

        exitButton = new PixelButton(
                "EXIT",
                new Color(210, 81, 126)
        );

        // PLAY button
        playButton.addActionListener(e -> {
            System.out.println("PLAY button clicked!");
            onPlay.run();
        });

        // HOW TO PLAY button
        howToPlayButton.addActionListener(e -> {
            System.out.println("HOW TO PLAY button clicked!");
            onHowToPlay.run();
        });

        // EXIT button
        exitButton.addActionListener(e -> {
            System.out.println("EXIT button clicked!");
            onExit.run();
        });

        add(playButton);
        add(howToPlayButton);
        add(exitButton);
    }

    @Override
    protected void paintOverlay(Graphics2D g) {

        drawCenteredText(
                g,
                "MAIN MENU",
                140,
                43,
                new Color(255, 230, 103)
        );

        drawCenteredText(
                g,
                "CHOOSE YOUR ADVENTURE",
                175,
                15,
                Color.WHITE
        );
    }

    @Override
    public void doLayout() {

        int width = 270;
        int height = 60;

        int x = (getWidth() - width) / 2;

        int startY = (int) (getHeight() * 0.40);

        playButton.setBounds(x, startY, width, height);

        howToPlayButton.setBounds(
                x, startY + 75, width, height
        );

        exitButton.setBounds(
                x, startY + 150, width, height
        );
    }
}
