<%-- 
    Document   : index
    Created on : Dec 23, 2026, 4:15:28 PM
    Author     : MARCHIKA RUITAN
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.List, model.Pengajuan"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Pengajuan Stok - Kastok</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css">
</head>
<body class="container py-4">
    <h2 class="mb-3">Daftar Pengajuan Stok</h2>
    <table class="table table-bordered">
        <thead class="table-dark">
            <tr>
                <th>No</th><th>Barang</th><th>Pengaju</th><th>Jenis</th>
                <th>Jumlah</th><th>Alasan</th><th>Status</th><th>Tanggal</th>
            </tr>
        </thead>
        <tbody>
        <%
            List<Pengajuan> daftar = (List<Pengajuan>) request.getAttribute("daftar");
            int no = 1;
            for (Pengajuan p : daftar) {
        %>
            <tr>
                <td><%= no++ %></td>
                <td><%= p.getNamaBarang() %></td>
                <td><%= p.getNamaPengaju() %></td>
                <td><%= p.getJenis() %></td>
                <td><%= p.getJumlah() %></td>
                <td><%= p.getAlasan() %></td>
                <td><%= p.getStatus() %></td>
                <td><%= p.getTanggal() %></td>
            </tr>
        <% } %>
        </tbody>
    </table>
</body>
</html>