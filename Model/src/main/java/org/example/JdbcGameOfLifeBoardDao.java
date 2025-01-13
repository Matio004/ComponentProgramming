package org.example;

import org.example.exceptions.DaoException;
import org.example.exceptions.DaoJdbcException;

import java.io.*;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;


public class JdbcGameOfLifeBoardDao implements Dao<GameOfLifeBoard>{

    private static String JdbcURL = "jdbc:postgresql://localhost:5432/game_of_life?currentSchema=public&user=postgres&password=postgres&password=GameOfLife2025";

    private String path;
    private static Connection connection ;

    public JdbcGameOfLifeBoardDao(String path) throws DaoJdbcException {
        try {
            connection = DriverManager.getConnection(JdbcURL);
            connection.setAutoCommit(false);
        } catch (SQLException e) {
            throw new DaoJdbcException(DaoJdbcException.DATABASE_ERROR, e);
        }
        this.path = path;
        /*
        createTable(
                "CREATE TABLE Board (" +
                        "  board_id SERIAL PRIMARY KEY NOT NULL, " +
                        "  name VARCHAR(255), " +
                        "  width INT NOT NULL, " +
                        "  height INT NOT NULL" +
                        ")"
        );

        createTable(
                "CREATE TABLE Cell (" +
                        "  cell_id SERIAL PRIMARY KEY NOT NULL, " +
                        "  board_id INT NOT NULL REFERENCES Board(board_id) ON DELETE CASCADE, " +
                        "  x INT NOT NULL, " +
                        "  y INT NOT NULL, " +
                        "  value BOOLEAN NOT NULL, " +
                        "  UNIQUE (board_id, x, y)" +
                        ")"
        );


            /*
            try{
                connection.commit();
            }catch(SQLException se){
                throw new DaoJdbcException(DaoJdbcException.DATABASE_ERROR, se);
            }
            */

        }

    private void createTable(String createTableStatement) throws DaoJdbcException {
        try{
            Statement tableStatement = connection.createStatement();
            tableStatement.execute(createTableStatement);
        } catch (SQLException e) {
            throw new DaoJdbcException(DaoJdbcException.DATABASE_ERROR, e);
        }
    }

    @Override
    public GameOfLifeBoard read() throws DaoException {
        try (
                FileInputStream inputStream = new FileInputStream(path);
                ObjectInputStream input = new ObjectInputStream(inputStream)
        ) {
            return (GameOfLifeBoard) input.readObject();
        } catch (IOException e) {
            throw new DaoException(DaoException.READ_ERROR, e);
        } catch (ClassNotFoundException e) {
            throw new DaoException(DaoException.NO_CLASS_ERROR, e);
        }
    }

    @Override
    public void write(GameOfLifeBoard obj) throws DaoException {
        try (
                FileOutputStream outputStream = new FileOutputStream(path);
                ObjectOutputStream output = new ObjectOutputStream(outputStream)
        ) {
            output.writeObject(obj);
        } catch (IOException e) {
            throw new DaoException(DaoException.WRITE_ERROR, e);
        }
    }

    @Override
    public void close() {
    }
}
