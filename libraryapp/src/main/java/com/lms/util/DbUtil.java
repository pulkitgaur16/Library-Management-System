package com.lms.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DbUtil {

    private static final String HOST = getEnv("MYSQLHOST", "localhost");
    private static final String PORT = getEnv("MYSQLPORT", "3306");
    private static final String DB_NAME = getEnv("MYSQLDATABASE", "library_db");
    private static final String USERNAME = getEnv("MYSQLUSER", "root");
    private static final String PASSWORD = getEnv("MYSQLPASSWORD", "");
    private static final String USE_SSL = getEnv("MYSQL_USE_SSL", "false");

    private static final String URL = String.format(
        "jdbc:mysql://%s:%s/%s?useSSL=%s&allowPublicKeyRetrieval=true&serverTimezone=UTC",
        HOST, PORT, DB_NAME, USE_SSL
    );

    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new ExceptionInInitializerError("MySQL JDBC Driver not found: " + e.getMessage());
        }
    }

    private static String getEnv(String key, String defaultValue) {
        String value = System.getenv(key);
        return (value != null && !value.isEmpty()) ? value : defaultValue;
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USERNAME, PASSWORD);
    }
}