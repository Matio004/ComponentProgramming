package org.example;

import org.example.exceptions.DaoException;
import org.example.exceptions.DaoJdbcException;

import java.sql.*;

public class JdbcGameOfLifeBoardDao implements Dao<GameOfLifeBoard> {

    private static final String jdbcURL =
            "jdbc:postgresql://localhost:5432/game_of_life?" +
            "currentSchema=public&user=postgres&password=Gameoflife2025";

    private final String name;
    private final Connection connection;
    private static final String insertBoard = "INSERT INTO board (name, width, height) VALUES (?, ?, ?);";
    private static final String insertCell = "INSERT INTO cell (board_id, x, y, value) VALUES (?, ?, ?, ?);";
    private static final String getBoard = "SELECT width, height FROM board WHERE name = ?;";
    private static final String getCells = "SELECT cell.x, cell.y, cell.value FROM cell " +
            "JOIN board ON cell.board_id = board.board_id WHERE board.name = ?;";


    public JdbcGameOfLifeBoardDao(String name) throws DaoJdbcException {
        try {
            connection = DriverManager.getConnection(jdbcURL);
            connection.setAutoCommit(false);
        } catch (SQLException e) {
            throw new DaoJdbcException(DaoJdbcException.DATABASE_CONNECTION_ERROR, e);
        }
        this.name = name;

        if (tabelNotExists("board")) {
            createTable(
                    "CREATE TABLE board (" +
                            "board_id SERIAL PRIMARY KEY NOT NULL," +
                            "name VARCHAR(255), width INT NOT NULL," +
                            "height INT NOT NULL," +
                            "UNIQUE (name)" +
                            ");"
            );
        }
        if (tabelNotExists("cell")) {
            createTable(
                    "CREATE TABLE cell (" +
                            "  cell_id SERIAL PRIMARY KEY NOT NULL, " +
                            "  board_id INT NOT NULL REFERENCES Board(board_id) ON DELETE CASCADE, " +
                            "  x INT NOT NULL, " +
                            "  y INT NOT NULL, " +
                            "  value BOOLEAN NOT NULL, " +
                            "  UNIQUE (board_id, x, y)" +
                            ");"
            );
        }

        try {
            connection.commit();
        } catch(SQLException se) {
            throw new DaoJdbcException(DaoJdbcException.DATABASE_COMMIT_ERROR, se);
        }

        }

    private boolean tabelNotExists(String name) throws DaoJdbcException {
        String checkTableSql = "SELECT EXISTS (SELECT 1 FROM information_schema.tables WHERE table_name = ?)" +
                "AS table_existence;";

        try {
            PreparedStatement preparedStatement = connection.prepareStatement(checkTableSql);
            preparedStatement.setString(1, name);
            ResultSet resultSet = preparedStatement.executeQuery();
            if (resultSet.next()) {
                return !resultSet.getBoolean("table_existence");
            }

        } catch (SQLException e) {
            throw new DaoJdbcException(DaoJdbcException.QUERY_ERROR, e);
        }
        return true;
    }

    private void createTable(String createTableStatement) throws DaoJdbcException {
        try{
            Statement tableStatement = connection.createStatement();
            tableStatement.execute(createTableStatement);
        } catch (SQLException e) {
            throw new DaoJdbcException(DaoJdbcException.DATABASE_CONNECTION_ERROR, e);
        }
    }

    @Override
    public GameOfLifeBoard read() throws DaoException {
        GameOfLifeBoard board;
        try {
            var getBoard = connection.prepareStatement(JdbcGameOfLifeBoardDao.getBoard);
            getBoard.setString(1, name);
            var boardResults = getBoard.executeQuery();

            if (!boardResults.next()) {
                throw new DaoJdbcException(DaoJdbcException.QUERY_ERROR);
            }
            board = new GameOfLifeBoard(
                    boardResults.getInt("width"),
                    boardResults.getInt("height"),
                    new PlainGameOfLifeSimulator()
            );

            var getCells = connection.prepareStatement(JdbcGameOfLifeBoardDao.getCells);
            getCells.setString(1, name);
            var cellsResults = getCells.executeQuery();

            for (int i = 0; i < board.getWidth() * board.getHeight(); i++) {
                if (cellsResults.next()) {
                    board.set(
                            cellsResults.getInt("y"),
                            cellsResults.getInt("x"),
                            cellsResults.getBoolean("value"));
                }
            }

        } catch (SQLException e) {
            throw new DaoJdbcException(DaoJdbcException.QUERY_ERROR, e);
        }
        return board;
    }

    @Override
    public void write(GameOfLifeBoard obj) throws DaoException {
        try {
            var insertBoard = connection.prepareStatement(
                    JdbcGameOfLifeBoardDao.insertBoard, Statement.RETURN_GENERATED_KEYS
            );
            insertBoard.setString(1, name);
            insertBoard.setInt(2, obj.getWidth());
            insertBoard.setInt(3, obj.getHeight());
            insertBoard.execute();

            var boardId = insertBoard.getGeneratedKeys();

            if (!boardId.next()) {
                throw new DaoJdbcException(DaoJdbcException.QUERY_ERROR);
            }
            for (int i = 0; i < obj.getWidth(); i++) {
                for (int j = 0; j < obj.getHeight(); j++) {
                    var insertCell = connection.prepareStatement(JdbcGameOfLifeBoardDao.insertCell);
                    insertCell.setInt(1, boardId.getInt("board_id"));
                    insertCell.setInt(2, i);
                    insertCell.setInt(3, j);
                    insertCell.setBoolean(4, obj.get(j, i).getValue());
                    insertCell.execute();
                }
            }
            connection.commit();

        } catch (SQLException e) {
            throw new DaoJdbcException(DaoJdbcException.QUERY_ERROR, e);
        }
    }

    @Override
    public void close() throws DaoException {
        try {
            connection.rollback();
            connection.close();
        } catch (SQLException e) {
            throw new DaoJdbcException(DaoJdbcException.CONNECTION_CLOSE_ERROR, e);
        }
    }
}
