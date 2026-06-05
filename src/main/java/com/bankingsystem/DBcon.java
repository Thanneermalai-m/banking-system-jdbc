package com.bankingsystem;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBcon{

    private static final String URL =
            "jdbc:mysql://localhost:3306/banking_system";

    private static final String USER =
            "root";

    private static final String PASSWORD =
            "thanneer@123M";

    public static Connection getConnection() throws Exception {

        return DriverManager.getConnection(
                URL,
                USER,
                PASSWORD
        );
    }
}