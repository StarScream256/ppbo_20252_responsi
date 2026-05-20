/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package database;
import java.sql.*;

/**
 *
 * @author Lab Informatika
 */
public class DatabaseConnection {
    private static final String DB_URL = "jdbc:mysql://localhost/employee_db";
    private static final String DB_USERNAME = "root";
    private static final String DB_PASSWORD = "";
    private static Connection connection;
    
    public static Connection getConnection() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            connection = DriverManager.getConnection(DB_URL, DB_USERNAME, DB_PASSWORD);
            System.out.println("koneksi berhasil");
        } catch (Exception e) {
            System.out.println("koneksi gagal");
            e.printStackTrace();
        }
        return connection;
    }
}
