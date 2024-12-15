/*
package org.openjfx;

import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import org.example.GameOfLifeBoard;
import org.example.PlainGameOfLifeSimulator;

public class GameOfLifeBoardScreen {

    private final GameOfLifeBoard board;
    private final GameOfLifeApp parent;

    public GameOfLifeBoardScreen(GameOfLifeBoard board, GameOfLifeApp parent) {
        this.board = board;
        this.parent = parent;
    }

    public Scene createBoardScene() {
        int width = board.getWidth();
        int height = board.getHeight();

        GridPane grid = new GridPane();
        grid.setHgap(1);
        grid.setVgap(1);

        for (int row = 0; row < height; row++) {
            for (int col = 0; col < width; col++) {
                Rectangle rect = new Rectangle(20, 20);
                rect.setFill(board.get(row, col).getCellValue() ? Color.BLACK : Color.WHITE);
                rect.setStroke(Color.GRAY);

                final int r = row, c = col;
                rect.setOnMouseClicked(e -> toggleCell(r, c));

                grid.add(rect, col, row);
            }
        }

        Button nextStepButton = new Button("Next Step");
        nextStepButton.setOnAction(e -> {
            new PlainGameOfLifeSimulator().doStep(board);
            updateGrid(grid);
        });

        Button configButton = new Button("Config");
        configButton.setOnAction(e -> {
            parent.toConfig();
        });

        VBox layout = new VBox(10);
        layout.getChildren().addAll(grid, nextStepButton, configButton);

        return new Scene(layout, 600, 600);
    }

    private void updateGrid(GridPane grid) {
        int width = board.getWidth();
        int height = board.getHeight();

        for (int row = 0; row < height; row++) {
            for (int col = 0; col < width; col++) {
                Rectangle rect = (Rectangle) grid.getChildren().get(row * width + col);
                rect.setFill(board.get(row, col).getCellValue() ? Color.BLACK : Color.WHITE);
            }
        }
    }

    private void toggleCell(int row, int col) {
        boolean currentState = board.get(row, col).getCellValue();
        board.set(row, col, !currentState);
    }
}

*/
