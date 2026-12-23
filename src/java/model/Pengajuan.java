/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author MARCHIKA RUITAN
 */
public class Pengajuan {

    private int id;
    private String namaBarang;
    private String namaPengaju;
    private String jenis;
    private int jumlah;
    private String alasan;
    private String status;
    private Timestamp tanggal;

    public static List<Pengajuan> getAll() throws SQLException {
        String sql = "SELECT p.*, b.nama AS nama_barang, u.nama AS nama_pengaju "
                + "FROM pengajuan p "
                + "JOIN barang b ON p.barang_id = b.id "
                + "JOIN users u ON p.user_id = u.id "
                + "ORDER BY p.id DESC";

        List<Pengajuan> daftar = new ArrayList<>();
        try (Connection conn = JDBC.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Pengajuan p = new Pengajuan();
                p.id = rs.getInt("id");
                p.namaBarang = rs.getString("nama_barang");
                p.namaPengaju = rs.getString("nama_pengaju");
                p.jenis = rs.getString("jenis");
                p.jumlah = rs.getInt("jumlah");
                p.alasan = rs.getString("alasan");
                p.status = rs.getString("status");
                p.tanggal = rs.getTimestamp("tanggal");
                daftar.add(p);
            }
        }
        return daftar;
    }

    public int getId() { return id; }
    public String getNamaBarang() { return namaBarang; }
    public String getNamaPengaju() { return namaPengaju; }
    public String getJenis() { return jenis; }
    public int getJumlah() { return jumlah; }
    public String getAlasan() { return alasan; }
    public String getStatus() { return status; }
    public Timestamp getTanggal() { return tanggal; }

    // sementara, cuma buat tes
    public static void main(String[] args) throws SQLException {
        for (Pengajuan p : getAll()) {
            System.out.println(p.getNamaBarang() + " | " + p.getJenis()
                    + " " + p.getJumlah() + " | " + p.getStatus());
        }
    }
}
