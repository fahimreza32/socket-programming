package server;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * DBConnection.java
 * Course: SE-409 - Advanced Enterprise Java
 * Student: Fahim Reza | ID: 1032
 *
 * Handles MySQL database connection using JDBC.
 */
public class DBConnection {

    private static final String URL      = "jdbc:mysql://localhost:3306/student_info_db";
    private static final String USER     = "root";      // change if needed
    private static final String PASSWORD = "";          // change to your MySQL password

    public static Connection getConnection() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (ClassNotFoundException e) {
            throw new SQLException("MySQL JDBC Driver not found. Add mysql-connector-j.jar to classpath.", e);
        }
    }
}
