package com.frauddetection.config;

import java.sql.DriverManager;
import java.sql.Connection;
import java.sql.SQLException;

public class DBConnection {
    private static Connection instance = null;
    public DBConnection(){}

    private static final String url = "jdbc:mysql://localhost:3306/fraudproject";
    private static final String user = "root";
    private static final String password = System.getenv("DB_PASSWoRD");

    public static Connection getConnection() throws SQLException {
        if (instance == null || instance.isClosed()){
            instance = DriverManager.getConnection(url,user,password);
            return instance;
        }
        return instance;
    }

}
