/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.util.LinkedHashMap;
import java.util.Map;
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

        public static Map<Integer, String> getPilihanBarang() throws SQLException {
        Map<Integer, String> pilihan = new LinkedHashMap<>();
        try (Connection conn = JDBC.getConnection();
             PreparedStatement ps = conn.prepareStatement("SELECT id, nama FROM barang ORDER BY nama");
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                pilihan.put(rs.getInt("id"), rs.getString("nama"));
            }
        }
        return pilihan;
    }

    public static void tambah(int barangId, int userId, String jenis, int jumlah, String alasan)
            throws SQLException {
        String sql = "INSERT INTO pengajuan (barang_id, user_id, jenis, jumlah, alasan) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = JDBC.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, barangId);
            ps.setInt(2, userId);
            ps.setString(3, jenis);
            ps.setInt(4, jumlah);
            ps.setString(5, alasan);
            ps.executeUpdate();
        }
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
