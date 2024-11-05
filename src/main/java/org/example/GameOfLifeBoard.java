package org.example;


import java.util.ArrayList;
import java.util.Arrays;
import java.util.Objects;
import java.util.Random;

import static java.lang.Math.floorMod;

public class GameOfLifeBoard implements Subject {
    private final GameOfLifeCell[] board;
    private final int width;
    private final int height;

    private final GameOfLifeSimulator simulator;
    private ArrayList<Observer> observers = new ArrayList<>();

    /**
     * Copies all fields, copies each cell from the board and binds them.
     * @param gameOfLifeBoard object to copy
     */
    public GameOfLifeBoard(GameOfLifeBoard gameOfLifeBoard) {
        this.width = gameOfLifeBoard.width;
        this.height = gameOfLifeBoard.height;

        this.simulator = gameOfLifeBoard.simulator;

        board = new GameOfLifeCell[width * height];

        for (int i = 0; i < board.length; i++) {
            board[i] = new GameOfLifeCell(gameOfLifeBoard.board[i]);
        }

        bindNeighbours();

        this.observers = new ArrayList<>();
    }

    /**
     * Creates table of int to match size of the board. 1 bit is one cell.
     * Top left corner is the youngest bit.
     *
     * @param width int width of the board
     * @param height int height of the board
     * @param simulator {@link GameOfLifeSimulator} implementation
     */
    public GameOfLifeBoard(int width, int height, GameOfLifeSimulator simulator) throws NullPointerException {
        this.width = width;
        this.height = height;

        if (simulator == null) {
            throw new NullPointerException("Simulator can not be null!");
        }
        this.simulator = simulator;

        board = new GameOfLifeCell[width * height];
        Random random = new Random();

        for (int i = 0; i < board.length; i++) {
            board[i] = new GameOfLifeCell(random.nextBoolean());
        }

        bindNeighbours();
    }

    /**
     * Clones given table.
     *
     * @param board 2 dimensional table
     * @param width int width of the board
     * @param height int height of the board
     * @param simulator {@link GameOfLifeSimulator} implementation
     */
    public GameOfLifeBoard(boolean[] board, int width, int height, GameOfLifeSimulator simulator) {
        this.width = width;
        this.height = height;
        if (simulator == null) {
            throw new NullPointerException("Simulator can not be null!");
        }
        this.simulator = simulator;

        this.board = new GameOfLifeCell[width * height];

        for (int i = 0; i < this.board.length; i++) {
            this.board[i] = new GameOfLifeCell(board[i]);
        }

        bindNeighbours();
    }

    private void bindNeighbours() {
        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
                get(i, j).setNeighbours(getNeighbours(i, j));
            }
        }
    }

    private GameOfLifeCell[] getNeighbours(int y, int x) {
        GameOfLifeCell[] temp = new GameOfLifeCell[8];

        for (int i = -1, index = 0; i < 2; i++) {
            for (int j = -1; j < 2; j++) {
                if (i == 0 && j == 0) {
                    continue;
                }
                temp[index] = get(floorMod(y + i, height), floorMod(x + j, width));
                index++;
            }
        }
        return temp;
    }

    /**
     * Distance in line from the youngest bit of board[0].
     * Ensuring the row and column indices are valid.
     *
     * @param y row
     * @param x col
     * @return index of cell counting from top left
     * @throws IndexOutOfBoundsException if index is lower than 0 or higher than possible
     */
    private int getIndex(int y, int x) throws IndexOutOfBoundsException {
        // Java % is not math accurate
        if (y < 0) {
            throw new IndexOutOfBoundsException("Row index " + y + " is lower than 0");
        }
        if (x < 0) {
            throw new IndexOutOfBoundsException("Col index " + x + " is lower than 0");
        }
        if (y >= height) {
            throw new IndexOutOfBoundsException(
                    "Row index " + y + " is out if bounds - height of the board is " + height + '.'
            );
        }
        if (x >= width) {
            throw new IndexOutOfBoundsException(
                    "Col index " + x + " is out if bounds - width of the board is " + width + '.'
            );
        }
        return y * width + x;
    }

    /**
     * Checks whether the cell is dead or alive.
     *
     * @param y row
     * @param x col
     * @return true - alive; false - dead
     * @throws IndexOutOfBoundsException of cell counting from top left
     */
    public GameOfLifeCell get(int y, int x) throws IndexOutOfBoundsException {
        return board[getIndex(y, x)];
    }

    /**
     * Gets and returns one row from the board.
     *
     * @param y row index
     * @return reference to {@link GameOfLifeRow} with references of {@link GameOfLifeCell}'s
     * @throws IndexOutOfBoundsException when index out of bounds: lower than 0 or higher than height
     */
    public GameOfLifeRow getRow(int y) throws IndexOutOfBoundsException {
        GameOfLifeRow row = new GameOfLifeRow(width);

        for (int i = 0; i < width; i++) {
            row.append(get(y, i));
        }
        return row;
    }

    /**
     * Gets and returns one column from the board.
     *
     * @param x column reference
     * @return reference to {@link GameOfLifeColumn} with references of {@link GameOfLifeColumn}'s
     * @throws IndexOutOfBoundsException when index out of bounds: lower than 0 or higher than width
     */
    public GameOfLifeColumn getColumn(int x) throws IndexOutOfBoundsException {
        GameOfLifeColumn column = new GameOfLifeColumn(height);

        for (int i = 0; i < height; i++) {
            column.append(get(i, x));
        }
        return column;
    }

    /**
     * Inserts value into given position.
     *
     * @param y row
     * @param x col
     * @param value true - alive; false - dead
     * @throws IndexOutOfBoundsException of cell counting from top left
     */
    public void set(int y, int x, boolean value) throws IndexOutOfBoundsException {
        board[getIndex(y, x)].updateState(value);
        notifyObservers();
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
        return width == that.width && height == that.height && Objects.deepEquals(board, that.board);
    }

    /**
     * If hashes are equal it means all attributes are the same.
     *
     * @return hash code
     */
    @Override
    public int hashCode() {
        return Objects.hash(Arrays.hashCode(board), width, height);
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
                stringBuilder.append(get(i, j).getCellValue());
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


    /**
     * Attach new observer to the list of observers
     * @param observer observer
     */
    @Override
    public void attach(Observer observer) {
        observers.add(observer);
    }

    /**
     * Detach observer from the list if the given name is equal to the name of the observer
     * @param name name
     */
    @Override
    public void detach(String name) {
        observers.removeIf((object)-> name.equals(object.getName()));
    }

    /**
     * Notify all observers
     */
    @Override
    public void notifyObservers() {
        for (Observer observer: observers) {
            observer.update(this);
        }
    }
}
