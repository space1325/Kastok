<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.text.SimpleDateFormat, java.util.List, java.util.Map, model.Pengajuan"%>
<%!
    // Supaya teks dari pengguna tidak terbaca sebagai kode HTML
    private String aman(String s) {
        if (s == null || s.isEmpty()) return "-";
        return s.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;").replace("\"", "&quot;");
    }
%>
<%
    List<Pengajuan> daftar = (List<Pengajuan>) request.getAttribute("daftar");
    Map<Integer, String> pilihan = (Map<Integer, String>) request.getAttribute("pilihanBarang");
    SimpleDateFormat format = new SimpleDateFormat("dd/MM/yyyy HH:mm");
%>
<jsp:include page="/layout/atas.jsp">
    <jsp:param name="judul" value="Pengajuan Perubahan"/>
    <jsp:param name="menu" value="pengajuan"/>
</jsp:include>

<section class="kartu">
    <h2>Buat Pengajuan</h2>
    <form action="<%= request.getContextPath() %>/pengajuan" method="post" class="form-grid">
        <div>
            <label for="barang_id">Barang</label>
            <select id="barang_id" name="barang_id" required>
                <option value="">Pilih barang</option>
                <% for (Map.Entry<Integer, String> b : pilihan.entrySet()) { %>
                <option value="<%= b.getKey() %>"><%= aman(b.getValue()) %></option>
                <% } %>
            </select>
        </div>
        <div>
            <label for="jenis">Jenis</label>
            <select id="jenis" name="jenis" required>
                <option value="tambah">Tambah stok</option>
                <option value="kurang">Kurangi stok</option>
            </select>
        </div>
        <div>
            <label for="jumlah">Jumlah</label>
            <input id="jumlah" type="number" name="jumlah" min="1" required>
        </div>
        <div class="penuh">
            <label for="alasan">Alasan / keterangan</label>
            <textarea id="alasan" name="alasan" maxlength="255" required></textarea>
        </div>
        <div class="penuh">
            <button type="submit" class="btn">Kirim Pengajuan</button>
        </div>
    </form>
</section>

<section class="kartu">
    <h2>Daftar Pengajuan</h2>
    <table class="tabel">
        <thead>
            <tr>
                <th>Tanggal</th><th>Barang</th><th>Jenis</th><th>Jumlah</th>
                <th>Alasan</th><th>Diajukan oleh</th><th>Status</th>
            </tr>
        </thead>
        <tbody>
        <% if (daftar.isEmpty()) { %>
            <tr><td colspan="7">Belum ada pengajuan.</td></tr>
        <% } %>
        <% for (Pengajuan p : daftar) {
               String status = p.getStatus();
        %>
            <tr>
                <td><%= format.format(p.getTanggal()) %></td>
                <td><%= aman(p.getNamaBarang()) %></td>
                <td><%= "tambah".equals(p.getJenis()) ? "Tambah stok" : "Kurangi stok" %></td>
                <td><%= p.getJumlah() %></td>
                <td><%= aman(p.getAlasan()) %></td>
                <td><%= aman(p.getNamaPengaju()) %></td>
                <td><span class="badge badge-<%= status %>"><%= status.substring(0, 1).toUpperCase() + status.substring(1) %></span></td>
            </tr>
        <% } %>
        </tbody>
    </table>
</section>

<jsp:include page="/layout/bawah.jsp"/>
