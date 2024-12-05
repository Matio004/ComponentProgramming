package org.example;

import java.util.Random;

public enum Density {
    LOW(.1),
    MEDIUM(.3),
    HIGH(.5);

    private final double alivePercentage;

    Density(double v) {
        alivePercentage = v;
    }

    public void setDensity(GameOfLifeBoard board) {
        Random random = new Random();

        for (int i = 0; i < board.getHeight(); i++) {
            for (int j = 0; j < board.getWidth(); j++) {
                board.set(i, j, false);
            }
        }

        for (int i = 0; i < board.getWidth() * board.getHeight() * alivePercentage; i++) {
            board.set(
                    random.nextInt(board.getHeight()),
                    random.nextInt(board.getWidth()),
                    true
            );
        }
    }
}
