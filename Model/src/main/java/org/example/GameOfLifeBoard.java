package org.example;

import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import org.example.observer.Subject;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.util.*;

import static java.lang.Math.floorMod;

public class GameOfLifeBoard extends Subject implements Externalizable, Cloneable {
    private GameOfLifeCell[] board;
    private int width;
    private int height;

    private GameOfLifeSimulator simulator;

    /**
     * Copies all fields, copies each cell from the board and binds them.
     *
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
    }

    /**
     * Creates table of int to match size of the board. 1 bit is one cell.
     * Top left corner is the youngest bit.
     *
     * @param width     int width of the board
     * @param height    int height of the board
     * @param countAlive count of alive cells in board
     * @param simulator {@link GameOfLifeSimulator} implementation
     * @throws NullPointerException if simulator is null
     * @throws IndexOutOfBoundsException if countAlive > width * height
     */
    public GameOfLifeBoard(
            int width, int height, int countAlive,
            GameOfLifeSimulator simulator
    ) throws NullPointerException, IndexOutOfBoundsException {
        this.width = width;
        this.height = height;

        if (simulator == null) {
            throw new NullPointerException("Simulator can not be null!");
        }
        this.simulator = simulator;

        board = new GameOfLifeCell[width * height];

        if (board.length < countAlive) {
            throw new IndexOutOfBoundsException("Count alive cells must be lower than board size!");
        }

        for (int i = 0; i < countAlive; i++) {
            board[i] = new GameOfLifeCell(true);
        }

        for (int i = countAlive; i < board.length; i++) {
            board[i] = new GameOfLifeCell(false);
        }

        Collections.shuffle(Arrays.asList(board));

        bindNeighbours();
    }

    /**
     * Clones given table.
     *
     * @param board 2-dimensional table
     * @param width int width of the board
     * @param height int height of the board
     * @param simulator {@link GameOfLifeSimulator} implementation
     * @throws NullPointerException if simulator is null
     */
    public GameOfLifeBoard(
            boolean[] board, int width, int height, GameOfLifeSimulator simulator
    ) throws NullPointerException {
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

    /**
     * Constructor for Externalizable.
     */
    public GameOfLifeBoard() {
    }

    public GameOfLifeBoard(int width, int height, GameOfLifeSimulator simulator) throws NullPointerException {
        Objects.requireNonNull(simulator);

        board = new GameOfLifeCell[width * height];
        for (int i = 0; i < board.length; i++) {
            board[i] = new GameOfLifeCell(false);
        }
        this.width = width;
        this.height = height;
        this.simulator = simulator;

        bindNeighbours();
    }

    /**
     * Binds neighbors to each cell.
     */
    private void bindNeighbours() {
        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
                get(i, j).setNeighbours(getNeighbours(i, j));
            }
        }
    }

    /**
     * Get table of 8 cells representing neighbors.
     *
     * @param y cell y coordinate
     * @param x cell x coordinate
     * @return table of cells length 8
     */
    private GameOfLifeCell[] getNeighbours(int y, int x) {
        GameOfLifeCell[] temp = new GameOfLifeCell[8];

        for (int i = -1, index = 0; i < 2; i++) {
            for (int j = -1; j < 2; j++) {
                if (i == 0 && j == 0) {
                    continue;
                }
                // Java % is not math accurate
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

        GameOfLifeBoard board1 = (GameOfLifeBoard) o;

        return new EqualsBuilder()
                .append(width, board1.width)
                .append(height, board1.height)
                .append(board, board1.board).isEquals();
    }

    /**
     * If hashes are equal it means all attributes are the same.
     *
     * @return hash code
     */
    @Override
    public int hashCode() {
        return new HashCodeBuilder(17, 37)
                .append(board)
                .append(width)
                .append(height).toHashCode();
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("width", width)
                .append("height", height)
                .append("board", board)
                .append("simulator", simulator)
                .toString();
    }

    /**
     * Writes object to stream.
     * @param out the stream to write the object to
     * @throws IOException Any of the usual Input/ Output related exceptions
     */
    @Override
    public void writeExternal(ObjectOutput out) throws IOException {
        out.writeObject(board);
        out.writeInt(width);
        out.writeInt(height);
        out.writeObject(simulator);
        out.flush();
    }

    /**
     * Reads from stream, binds neighbors.
     * @param in the stream to read data from in order to restore the object
     * @throws IOException If any of the usual Input/ Output related exceptions occur
     * @throws ClassNotFoundException If the class of a serialized object cannot be found
     */
    @Override
    public void readExternal(ObjectInput in) throws IOException, ClassNotFoundException {
        board = (GameOfLifeCell[]) in.readObject();
        width = in.readInt();
        height = in.readInt();
        simulator = (GameOfLifeSimulator) in.readObject();
        bindNeighbours();
    }

    /**
     * Clones an object the same way as the copy constructor does.
     * @return new object, skips cloning simulator
     */
    @Override
    public GameOfLifeBoard clone() {
        GameOfLifeBoard clone;
        try {
            clone = (GameOfLifeBoard) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }

        clone.width = width;
        clone.height = height;

        clone.simulator = simulator;

        clone.board = new GameOfLifeCell[board.length];

        for (int i = 0; i < board.length; i++) {
            clone.board[i] = board[i].clone();
        }

        clone.bindNeighbours();
        return clone;
    }
}
