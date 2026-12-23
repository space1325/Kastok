/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author MARCHIKA RUITAN
 */
public class JDBC {

    private static final String URL = "jdbc:mysql://localhost:3306/kastok_pbo";
    private static final String USER = "root";
    private static final String PASSWORD = "";

    public static Connection getConnection() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new SQLException("Driver MySQL belum terpasang", e);
        }
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    // sementara, cuma buat tes koneksi
    public static void main(String[] args) {
        try (Connection conn = getConnection()) {
            System.out.println("Koneksi berhasil!");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
