package com.macchiato.repository;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
public class ConnectionFactory {

    private static  final String JDBC_URL = "jdbc:sqlite:macchiato.db";
    public static Connection getConnection() throws SQLException{
        Connection conn = DriverManager.getConnection(JDBC_URL);
        return conn;
    }

}
