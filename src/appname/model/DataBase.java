package appname.model;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DataBase {
    private static final String URL = "jdbc:postgresql://10.134.178.24:5432/game";
    private static final String USER = "game";
    private static final String PASSWORD = "7sur7";


    public static Connection connection;

    //get connection
    public static Connection getConnection() {
        if (connection == null) {
            try {
                connection = DriverManager.getConnection(URL, USER, PASSWORD);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }

        return connection;
    }

    //close connection
    public static void closeConnection() {
        if (connection != null) {
            try {
                connection.close();
                System.out.println("Database connection closed.");
                connection = null;
            } catch (SQLException e) {
                throw new RuntimeException("Failed to close the database connection!", e);
            }
        }
    }

    public void endScreen(int game_id){



    }


}
