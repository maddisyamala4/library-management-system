package library.management;

import java.sql.*;

public class Conn {
    Connection c;
    Statement s;

    public Conn() {
        try {
            // Load MySQL driver
            Class.forName("com.mysql.cj.jdbc.Driver");  

            // Connect to database
            c = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/library_db", // your DB name
                "root",                                   // your MySQL username
                "system"                                // your MySQL password
            );

            // Create a statement
            s = c.createStatement();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
