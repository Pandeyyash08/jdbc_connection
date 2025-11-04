// package com.example.jdbcapp;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class PartAReadEmployee {
    public static void main(String[] args) {
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement()) {

            String query = "SELECT EmpID, Name, Salary FROM Employee";
            ResultSet rs = stmt.executeQuery(query);

            System.out.println("EmpID\tName\t\tSalary");
            System.out.println("-----------------------------------");

            while (rs.next()) {
                int id = rs.getInt("EmpID");
                String name = rs.getString("Name");
                double salary = rs.getDouble("Salary");

                System.out.println(id + "\t" + name + "\t\t" + salary);
            }

        } catch (Exception e) {
            System.out.println("⚠️ Error fetching data: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
