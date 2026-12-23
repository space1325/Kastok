/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import java.io.IOException;
import java.sql.SQLException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import model.Pengajuan;

/**
 *
 * @author MARCHIKA RUITAN
 */
@WebServlet("/pengajuan")
public class PengajuanController extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            request.setAttribute("daftar", Pengajuan.getAll());
            request.getRequestDispatcher("/pengajuan/index.jsp").forward(request, response);
        } catch (SQLException e) {
            throw new ServletException("Gagal mengambil data pengajuan", e);
        }
    }
}
