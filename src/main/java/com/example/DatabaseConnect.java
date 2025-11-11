package com.example;

import java.sql.Connection;
import java.sql.DriverManager;

public class DatabaseConnect {
    public static Connection initializeDatabase() throws Exception {
        String dbURL = "jdbc:mysql://localhost:3306/testdb";
        String username = "root";
        String password = "12345678";
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection(dbURL, username, password);
    }
}

