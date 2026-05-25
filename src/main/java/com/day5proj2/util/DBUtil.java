package com.day5proj2.util;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBUtil {

    private static final String URL =
            "jdbc:postgresql://localhost:5432/issuetracker";

    private static final String USER = "postgres";

    private static final String PASSWORD = "Niro2005";

    public static Connection getConnection() {

        try {

            Class.forName("org.postgresql.Driver");

            return DriverManager.getConnection(URL, USER, PASSWORD);

        } catch (Exception e) {

            e.printStackTrace();
        }

        return null;
    }
}