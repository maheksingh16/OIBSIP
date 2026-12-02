
package com.mahek.guessit;

import javax.swing.*;
import java.awt.*;

public class PixelButton extends JButton {

    private final Color buttonColor;

    public PixelButton(String text, Color color) {

        super(text);

        buttonColor = color;

        setFont(new Font(Font.MONOSPACED, Font.BOLD, 17));
        setForeground(Color.WHITE);

        setFocusPainted(false);
        setBorderPainted(false);
        setContentAreaFilled(false);
        setOpaque(false);

        setEnabled(true);
        setFocusable(true);
        setRolloverEnabled(true);

        setCursor(new Cursor(Cursor.HAND_CURSOR));

        setPreferredSize(new Dimension(260, 58));
    }

    @Override
    protected void paintComponent(Graphics graphics) {

        Graphics2D g = (Graphics2D) graphics.create();

        ButtonModel model = getModel();

        boolean hover = model.isRollover();
        boolean pressed = model.isPressed();

        Color mainColor = buttonColor;

        if (!isEnabled()) {
            mainColor = Color.GRAY;
        } else if (pressed) {
            mainColor = buttonColor.darker().darker();
        } else if (hover) {
            mainColor = buttonColor.brighter();
        }

        // Outer pixel border
        g.setColor(new Color(35, 16, 58));
        g.fillRect(0, 0, getWidth(), getHeight());

        // Main button body
        g.setColor(mainColor);
        g.fillRect(5, 5, getWidth() - 10, getHeight() - 11);

        // Top highlight
        g.setColor(mainColor.brighter());
        g.fillRect(5, 5, getWidth() - 10, 5);

        // Bottom shadow
        g.setColor(mainColor.darker());
        g.fillRect(5, getHeight() - 11, getWidth() - 10, 6);

        // Button text
        g.setFont(getFont());

        FontMetrics metrics = g.getFontMetrics();

        int textX = (getWidth() - metrics.stringWidth(getText())) / 2;
        int textY = (getHeight() - metrics.getHeight()) / 2
                + metrics.getAscent();

        g.setColor(new Color(45, 20, 65));
        g.drawString(getText(), textX + 2, textY + 2);

        g.setColor(Color.WHITE);
        g.drawString(getText(), textX, textY);

        g.dispose();
    }
}
