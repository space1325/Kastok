<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%
    String ctx = request.getContextPath();
    String judul = request.getParameter("judul");
    String menu = request.getParameter("menu");

    // Diisi oleh fitur login. Selama login belum ada, dianggap Admin Gudang.
    String role = (String) session.getAttribute("role");
    String username = (String) session.getAttribute("username");
    if (role == null) {
        role = "admin_gudang";
        username = "gudang";
    }
    boolean pemilik = "pemilik".equals(role);
    boolean kasir = "kasir".equals(role);
    String namaRole = pemilik ? "Pemilik Toko" : kasir ? "Kasir" : "Admin Gudang";
%>
<!DOCTYPE html>
<html lang="id">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Kastok | <%= judul %></title>
    <link rel="stylesheet" href="<%= ctx %>/css/kastok.css">
</head>
<body>
<aside class="sidebar">
    <div class="brand">
        <div class="brand-logo">K</div>
        <div>
            <div class="brand-nama">Kastok</div>
            <div class="brand-sub">Inventory Management</div>
        </div>
    </div>
    <nav class="menu">
        <a href="<%= ctx %>/dashboard" class="<%= "dashboard".equals(menu) ? "aktif" : "" %>">Dashboard</a>
        <a href="<%= ctx %>/barang" class="<%= "barang".equals(menu) ? "aktif" : "" %>">Data Barang</a>
        <% if (!kasir) { %>
        <a href="<%= ctx %>/stok" class="<%= "stok".equals(menu) ? "aktif" : "" %>">Manajemen Stok</a>
        <% } %>
        <% if (kasir) { %>
        <a href="<%= ctx %>/kasir" class="<%= "kasir".equals(menu) ? "aktif" : "" %>">Transaksi Penjualan</a>
        <% } %>
        <% if (kasir || pemilik) { %>
        <a href="<%= ctx %>/transaksi" class="<%= "transaksi".equals(menu) ? "aktif" : "" %>">Transaksi</a>
        <% } %>
        <% if (pemilik) { %>
        <a href="<%= ctx %>/laporan" class="<%= "laporan".equals(menu) ? "aktif" : "" %>">Laporan Penjualan</a>
        <% } %>
        <% if (!kasir) { %>
        <a href="<%= ctx %>/pengajuan" class="<%= "pengajuan".equals(menu) ? "aktif" : "" %>">Pengajuan Perubahan</a>
        <% } %>
    </nav>
    <div class="sidebar-bawah">
        <strong><%= namaRole %></strong>
        <a href="<%= ctx %>/logout">Logout</a>
    </div>
</aside>
<div class="utama">
    <header class="topbar">
        <div>
            <h1><%= judul %></h1>
            <small>Sistem Manajemen Inventaris dan Kasir Toko</small>
        </div>
        <strong><%= username %></strong>
    </header>
    <main class="isi">
