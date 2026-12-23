package controller;

import java.io.IOException;
import java.sql.SQLException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import model.Pengajuan;

@WebServlet("/pengajuan")
public class PengajuanController extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            request.setAttribute("pilihanBarang", Pengajuan.getPilihanBarang());
            request.setAttribute("daftar", Pengajuan.getAll());
            request.getRequestDispatcher("/pengajuan/index.jsp").forward(request, response);
        } catch (SQLException e) {
            throw new ServletException("Gagal mengambil data pengajuan", e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        try {
            int barangId = Integer.parseInt(request.getParameter("barang_id"));
            int jumlah = Integer.parseInt(request.getParameter("jumlah"));
            String jenis = request.getParameter("jenis");
            String alasan = request.getParameter("alasan");
            int userId = 3; // sementara Admin Gudang, nanti diambil dari login

            if (jumlah <= 0) {
                response.sendError(400, "Jumlah harus lebih dari 0");
                return;
            }
            Pengajuan.tambah(barangId, userId, jenis, jumlah, alasan);
            response.sendRedirect(request.getContextPath() + "/pengajuan");
        } catch (NumberFormatException e) {
            response.sendError(400, "Barang dan jumlah harus diisi dengan benar");
        } catch (SQLException e) {
            throw new ServletException("Gagal menyimpan pengajuan", e);
        }
    }
}
