
package com.mahek.guessit;

import java.awt.*;

public class WelcomeScreen extends PixelArtPanel {

    private final PixelButton startButton;

    public WelcomeScreen(Runnable onStart) {

        setLayout(null);

        startButton = new PixelButton(
                "START GAME",
                new Color(225, 67, 155)
        );

        startButton.addActionListener(e -> onStart.run());

        add(startButton);
    }

    @Override
    protected void paintOverlay(Graphics2D g) {

        drawCenteredText(
                g,
                "LET'S PLAY",
                145,
                27,
                new Color(255, 231, 91)
        );

        drawCenteredText(
                g,
                "GUESS IT!",
                218,
                65,
                new Color(255, 226, 91)
        );

        drawCenteredText(
                g,
                "THE NUMBER CHALLENGE",
                265,
                17,
                new Color(180, 239, 255)
        );

        drawCenteredText(
                g,
                "A RETRO GAME OF LOGIC AND LUCK",
                295,
                12,
                new Color(255, 202, 239)
        );
    }

    @Override
    public void doLayout() {

        int buttonWidth = 260;
        int buttonHeight = 64;

        startButton.setBounds(
                (getWidth() - buttonWidth) / 2,
                (int) (getHeight() * 0.62),
                buttonWidth,
                buttonHeight
        );
    }
}
