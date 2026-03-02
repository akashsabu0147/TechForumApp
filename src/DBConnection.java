/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package techforumapp;

/**
 *
 * @author user
 */
import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
    public static Connection getConnection() {
        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");
            // Connect to your Oracle instance. Update localhost/port if hosted elsewhere.
            String url = "jdbc:oracle:thin:@//localhost:1521/free";
            String user = "C##akashsabu17";
            String pass = "akashSABU17#$";
            return DriverManager.getConnection(url, user, pass);
        } catch (Exception e) {
            System.out.println("Database Connection Error: " + e.getMessage());
            return null;
        }
    }
}