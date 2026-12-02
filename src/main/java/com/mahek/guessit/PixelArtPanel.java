
package com.mahek.guessit;

import javax.swing.*;
import java.awt.*;

public class PixelArtPanel extends JPanel {

    private static final int WIDTH = 960;
    private static final int HEIGHT = 540;

    public PixelArtPanel() {
        setOpaque(true);
    }

    @Override
    protected void paintComponent(Graphics graphics) {

        super.paintComponent(graphics);

        Graphics2D g = (Graphics2D) graphics.create();

        g.setRenderingHint(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_OFF
        );

        double scale = Math.min(
                getWidth() / (double) WIDTH,
                getHeight() / (double) HEIGHT
        );

        int offsetX = (int) ((getWidth() - WIDTH * scale) / 2);
        int offsetY = (int) ((getHeight() - HEIGHT * scale) / 2);

        g.translate(offsetX, offsetY);
        g.scale(scale, scale);

        drawPixelWorld(g);
        paintOverlay(g);

        g.dispose();
    }

    private void drawPixelWorld(Graphics2D g) {

        // Purple sky
        g.setColor(new Color(105, 46, 155));
        g.fillRect(0, 0, WIDTH, HEIGHT);

        // Background gradient-like pixel stripes
        g.setColor(new Color(118, 53, 169));
        g.fillRect(0, 260, WIDTH, 80);

        g.setColor(new Color(126, 57, 170));
        g.fillRect(0, 340, WIDTH, 90);

        // Stars
        g.setColor(new Color(255, 235, 120));

        int[][] stars = {
                {45, 42}, {180, 55}, {350, 35},
                {520, 70}, {670, 38}, {900, 110},
                {820, 200}, {105, 210}, {430, 290}
        };

        for (int[] star : stars) {
            g.fillRect(star[0], star[1], 5, 5);
        }

        // Moon
        g.setColor(new Color(255, 222, 104));

        g.fillRect(780, 65, 48, 12);
        g.fillRect(768, 77, 72, 36);
        g.fillRect(780, 113, 48, 12);

        g.setColor(new Color(255, 237, 157));

        g.fillRect(790, 82, 12, 8);
        g.fillRect(816, 98, 8, 8);

        // Pixel clouds
        drawCloud(g, 85, 75);
        drawCloud(g, 400, 85);
        drawCloud(g, 700, 160);

        // City buildings
        int[] heights = {110, 145, 95, 170, 120, 150, 105, 180, 115, 145, 100, 155};

        int[] buildingColors = {
                53, 39, 103,
                71, 44, 125,
                57, 42, 110
        };

        int x = 0;

        for (int i = 0; i < heights.length; i++) {

            int h = heights[i];
            int w = 82;
            int y = 430 - h;

            int index = (i % 3) * 3;

            Color buildingColor = new Color(
                    buildingColors[index],
                    buildingColors[index + 1],
                    buildingColors[index + 2]
            );

            drawBuilding(g, x, y, w, h, buildingColor);

            x += 80;
        }

        // Ground
        g.setColor(new Color(44, 30, 80));
        g.fillRect(0, 430, WIDTH, 110);

        // Grass
        g.setColor(new Color(47, 166, 92));
        g.fillRect(0, 430, WIDTH, 12);

        g.setColor(new Color(92, 208, 111));

        for (int i = 0; i < WIDTH; i += 28) {
            g.fillRect(i, 424, 12, 8);
        }

        // Pixel platform
        g.setColor(new Color(184, 93, 167));
        g.fillRect(0, 470, WIDTH, 12);

        g.setColor(new Color(240, 148, 195));

        for (int i = 0; i < WIDTH; i += 32) {
            g.fillRect(i, 470, 16, 5);
        }

        g.setColor(new Color(78, 40, 112));
        g.fillRect(0, 482, WIDTH, 58);

        // Main pixel character
        drawCharacter(g, 755, 375);
    }

    private void drawCloud(Graphics2D g, int x, int y) {

        Color pink = new Color(238, 154, 227);
        Color light = new Color(255, 195, 240);

        g.setColor(pink);

        g.fillRect(x + 16, y, 40, 12);
        g.fillRect(x, y + 12, 88, 20);
        g.fillRect(x + 20, y + 32, 52, 10);

        g.setColor(light);

        g.fillRect(x + 28, y - 6, 26, 12);
        g.fillRect(x + 8, y + 7, 28, 8);
        g.fillRect(x + 55, y + 8, 20, 8);
    }

    private void drawBuilding(
            Graphics2D g,
            int x,
            int y,
            int width,
            int height,
            Color color) {

        g.setColor(color);
        g.fillRect(x, y, width, height);

        g.setColor(new Color(176, 83, 178));
        g.fillRect(x + 5, y - 8, width - 10, 8);

        // Windows
        for (int wy = y + 18; wy < 420; wy += 30) {

            for (int wx = x + 12; wx < x + width - 10; wx += 24) {

                g.setColor(new Color(255, 115, 206));
                g.fillRect(wx, wy, 10, 14);

                g.setColor(new Color(106, 215, 242));
                g.fillRect(wx + 3, wy + 3, 4, 8);
            }
        }
    }

    private void drawCharacter(Graphics2D g, int x, int y) {

        // Hair
        g.setColor(new Color(40, 22, 58));
        g.fillRect(x + 8, y, 32, 9);
        g.fillRect(x + 3, y + 8, 42, 9);

        // Face
        g.setColor(new Color(244, 173, 131));
        g.fillRect(x + 9, y + 12, 29, 24);

        // Hair fringe
        g.setColor(new Color(52, 28, 67));
        g.fillRect(x + 8, y + 10, 12, 8);
        g.fillRect(x + 27, y + 8, 12, 7);

        // Eyes
        g.setColor(Color.BLACK);
        g.fillRect(x + 16, y + 22, 4, 5);
        g.fillRect(x + 29, y + 22, 4, 5);

        // Shirt
        g.setColor(new Color(46, 111, 220));
        g.fillRect(x + 5, y + 38, 38, 32);

        // Shirt details
        g.setColor(new Color(75, 177, 244));
        g.fillRect(x + 20, y + 39, 7, 27);

        // Arms
        g.setColor(new Color(244, 173, 131));
        g.fillRect(x, y + 42, 7, 24);
        g.fillRect(x + 42, y + 42, 7, 24);

        // Pants
        g.setColor(new Color(36, 48, 112));
        g.fillRect(x + 7, y + 70, 14, 23);
        g.fillRect(x + 28, y + 70, 14, 23);

        // Shoes
        g.setColor(new Color(39, 24, 55));
        g.fillRect(x + 3, y + 91, 20, 7);
        g.fillRect(x + 27, y + 91, 20, 7);
    }

    protected void paintOverlay(Graphics2D g) {
        // Child screens draw their own text here.
    }

    protected void drawCenteredText(
            Graphics2D g,
            String text,
            int y,
            int size,
            Color color) {

        g.setFont(new Font(Font.MONOSPACED, Font.BOLD, size));

        FontMetrics metrics = g.getFontMetrics();

        int x = (WIDTH - metrics.stringWidth(text)) / 2;

        // Text shadow
        g.setColor(new Color(42, 16, 71));
        g.drawString(text, x + 4, y + 4);

        // Main text
        g.setColor(color);
        g.drawString(text, x, y);
    }
}
