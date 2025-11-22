package com.medical.servlet;

import com.medical.util.DBConnection;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;

@WebServlet("/saving")
public class SavingServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");
        String bankName = request.getParameter("bankName");
        String amountStr = request.getParameter("amount");
        String savedDate = request.getParameter("savedDate");

        double amount = Double.parseDouble(amountStr);

        try (Connection con = DBConnection.getConnection()) {
            if ("newBank".equals(action)) {
                // Insert new bank entry
                String insertSql = "INSERT INTO savings (user_id, bank_name, amount, created_at) VALUES (1, ?, ?, ?)";
                try (PreparedStatement ps = con.prepareStatement(insertSql)) {
                    ps.setString(1, bankName);
                    ps.setDouble(2, amount);
                    ps.setDate(3, java.sql.Date.valueOf(savedDate));
                    ps.executeUpdate();
                }
            } else if ("addAmount".equals(action)) {
                // Update existing bank
                String updateSql = "UPDATE savings SET amount = amount + ?, created_at = ? WHERE bank_name = ? AND user_id = 1";
                try (PreparedStatement ps = con.prepareStatement(updateSql)) {
                    ps.setDouble(1, amount);
                    ps.setDate(2, java.sql.Date.valueOf(savedDate));
                    ps.setString(3, bankName);
                    ps.executeUpdate();
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
            throw new ServletException(e);
        }

        response.sendRedirect("saving");
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        Map<String, Double> bankSavings = new HashMap<>();
        double total = 0.0;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(
                     "SELECT bank_name, SUM(amount) as total FROM savings GROUP BY bank_name")) {

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                String bank = rs.getString("bank_name");
                double amt = rs.getDouble("total");
                bankSavings.put(bank, amt);
                total += amt;
            }

        } catch (SQLException e) {
            e.printStackTrace();
            throw new ServletException(e);
        }

        request.setAttribute("bankSavings", bankSavings);
        request.setAttribute("totalSavings", total);

        request.getRequestDispatcher("saving.jsp").forward(request, response);
    }
}

