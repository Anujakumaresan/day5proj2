package com.issue.util;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    private static final String URL =
            "jdbc:postgresql://localhost:5432/issuetracker";

    private static final String USER = "postgres";

    private static final String PASSWORD = "anuja@2006";

    public static Connection getConnection() {

        Connection con = null;

        try {

            con = DriverManager.getConnection(
                    URL,
                    USER,
                    PASSWORD
            );

            System.out.println("PostgreSQL Connected Successfully");

        } catch (Exception e) {

            e.printStackTrace();
        }

        return con;
    }
}