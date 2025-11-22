package com.medical.servlet;

import com.medical.util.DBConnection;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.*;
import java.util.*;

@WebServlet("/purchaseHistory")
public class PurchaseHistoryServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String distributorId = request.getParameter("distributorId");
        String month = request.getParameter("month");

        if (distributorId == null || distributorId.isEmpty()) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Missing distributorId");
            return;
        }
        if (month == null || month.isEmpty()) {
            java.time.LocalDate today = java.time.LocalDate.now();
            month = today.getYear() + "-" + String.format("%02d", today.getMonthValue());
        }

        List<Map<String,Object>> transactions = new ArrayList<>();
        String distributorName = "";
        String distributorType = "";

        try (Connection con = DBConnection.getConnection()) {
            String sql = "SELECT d.name, d.dist_type, t.txn_date, t.debit_amount " +
                         "FROM transactions t " +
                         "JOIN distributors d ON t.distributor_id=d.id " +
                         "WHERE t.distributor_id=? AND DATE_FORMAT(t.txn_date, '%Y-%m')=? " +
                         "ORDER BY t.txn_date";
            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setInt(1, Integer.parseInt(distributorId));
                ps.setString(2, month);

                ResultSet rs = ps.executeQuery();
                while (rs.next()) {
                    distributorName = rs.getString("name");
                    distributorType = rs.getString("dist_type");

                    Map<String,Object> row = new HashMap<>();
                    row.put("date", rs.getDate("txn_date"));
                    row.put("amount", rs.getDouble("debit_amount"));
                    transactions.add(row);
                }
            }
        } catch (SQLException e) {
            throw new ServletException("Database error", e);
        }

        request.setAttribute("transactions", transactions);
        request.setAttribute("distributorName", distributorName);
        request.setAttribute("distributorType", distributorType);
        request.setAttribute("month", month);

        request.getRequestDispatcher("purchaseHistory.jsp").forward(request, response);
    }
}
