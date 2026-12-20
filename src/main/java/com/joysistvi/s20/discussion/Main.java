package com.joysistvi.s20.discussion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.ResultSet;

public class Main {

    static String url = "jdbc:mysql://localhost:3306/studio_db";
    static String username = "root";
    static String password = "";

    public static void main(String[] args) {

    }

    // Ducking Exception
    static Connection connect() throws SQLException{
        return  DriverManager.getConnection(url, username, password);
    }

    static void viewArtists(){
//        String query = "SELECT * FROM artists";

        // Try-with resources automatically closes Connection, Statement and ResultSet
        try (Connection conn = connect();
             Statement stmnt = conn.createStatement(); // Create Statement object to send SQL statement
//             ResultSet res = stmnt.executeQuery(query); // Execute query and store the returned rows to resultset
        ) {

        } catch (SQLException e) {

        }
    }

}
