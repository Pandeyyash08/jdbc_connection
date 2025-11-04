// package com.example.jdbcapp;

import java.sql.Connection;
import java.sql.SQLException;

public class TestDBConnection {
    public static void main(String[] args) {
        try {
            // Try to establish the connection
            Connection conn = DBConnection.getConnection();
            
            if (conn != null) {
                System.out.println("✅ Database connected successfully!");
                conn.close(); // Always close after use
            } else {
                System.out.println("❌ Failed to connect to the database!");
            }
        } catch (SQLException e) {
            System.out.println("⚠️ Error while connecting to database:");
            e.printStackTrace();
        }
    }
}
