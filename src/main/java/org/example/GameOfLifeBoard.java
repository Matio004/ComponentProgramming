package org.example;


import java.util.Arrays;
import java.util.Objects;
import java.util.Random;

public class GameOfLifeBoard {
    private final GameOfLifeCell[][] cells;
    private final int width;
    private final int height;
    private final GameOfLifeSimulator simulator;

    public GameOfLifeBoard(GameOfLifeBoard gameOfLifeBoard) {
        this.width = gameOfLifeBoard.width;
        this.height = gameOfLifeBoard.height;
        this.cells = new GameOfLifeCell[width][height];
        this.simulator = gameOfLifeBoard.simulator;

        initializeCells();
    }

    private void initializeCells() {
        for(int y = 0; y < height; y++) {
            for(int x = 0; x < width; x++) {
                cells[y][x] = new GameOfLifeCell(false, null);
            }
        }
        setNeighbours();
    }

    private void setNeighbours() {
        for(int y = 0; y < height; y++) {
            for(int x = 0; x < width; x++) {
                GameOfLifeCell[] neighbours = getNeighborCells(y, x);
                cells[y][x].setNeighbours(neighbours);
            }
        }
    }

    private GameOfLifeCell[] getNeighborCells(int y, int x) {
                GameOfLifeCell[] neighbours = new GameOfLifeCell[8];
        int neighborsArrayPositionIndex = 0;
        for (int ro = 0; ro < 8; ro++) {
            for (int co = 0; co < 8; co++) {
                if (ro == 0 && co == 0) continue;
                int Nx = x + ro;
                int Ny = y + co;

                if (Nx >= 0 && Nx < width && Ny >= 0 && Ny < height) {
                    neighbours[neighborsArrayPositionIndex++] = cells[Ny][Nx];
                }
            }
        }
        return neighbours;
    }

    public GameOfLifeCell getCell(int x, int y) {
        if(y < 0 || y >= height || x < 0 || x >= width) {
            throw new IndexOutOfBoundsException("Cell position not valid");
        }
        return cells[y][x];
    }

    /**
     * Calls {@link GameOfLifeSimulator}.doStep().
     */
    public void doSimulationStep() {
        simulator.doStep(this);
    }

    /**
     * Auto generated method.
     *
     * @param o any object
     * @return true - equal; false - not
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        GameOfLifeBoard that = (GameOfLifeBoard) o;
        return width == that.width && height == that.height && Objects.deepEquals(cells, that.cells);
    }

    /**
     * If hashes are equal it means all attributes are the same.
     *
     * @return hash code
     */
    @Override
    public int hashCode() {
        return Objects.hash(Arrays.hashCode(cells), width, height);
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("GameOfLife{width=");
        stringBuilder.append(width);
        stringBuilder.append(", height=");
        stringBuilder.append(height);
        stringBuilder.append(", board=[\"");

        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
                stringBuilder.append(getCell(i, j).getCellValue() ? 1 : 0);
            }
            stringBuilder.append("\"");

            if (i + 1 < height) {
                stringBuilder.append(", \"");
            }
        }
        stringBuilder.append("], simulator=");
        stringBuilder.append(simulator.getClass().getName());
        stringBuilder.append("}");
        return stringBuilder.toString();
    }
}


