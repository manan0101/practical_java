package com.jm;
import java.sql.*;

public class DB {
    public static Connection connect() throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/exam25", "root", "YOUR_PASSWORD");
    }
}
