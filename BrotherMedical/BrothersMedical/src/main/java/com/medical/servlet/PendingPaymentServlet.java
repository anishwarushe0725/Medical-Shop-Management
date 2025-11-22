package com.medical.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.*;

import com.medical.util.DBConnection;

//@WebServlet("/pendingPayment")
//public class PendingPaymentServlet extends HttpServlet {
//    private static final long serialVersionUID = 1L;
//
//    @Override
//    protected void doGet(HttpServletRequest request, HttpServletResponse response)
//            throws ServletException, IOException {
//
//        // 1. Optional filters from request
//        String distributorType = request.getParameter("dist_type"); // human, veterinary, etc.
//        String month = request.getParameter("month"); // format YYYY-MM
//        if (month == null || month.isEmpty()) {
//            // Default to current month
//            java.time.LocalDate today = java.time.LocalDate.now();
//            month = today.getYear() + "-" + String.format("%02d", today.getMonthValue());
//        }
//
//        // 2. SQL query with optional filters
//        String sql = "SELECT d.name, d.dist_type, t.credit_amount, t.debit_amount, t.txn_date " +
//                     "FROM transactions t " +
//                     "JOIN distributors d ON t.distributor_id = d.id " +
//                     "WHERE DATE_FORMAT(t.txn_date, '%Y-%m') = ?";
//
//        if (distributorType != null && !distributorType.isEmpty()) {
//            sql += " AND d.dist_type = ?";
//        }
//
//        List<Map<String, Object>> transactions = new ArrayList<>();
//        double totalPending = 0.0;
//
//        try (Connection con = DBConnection.getConnection();
//             PreparedStatement ps = con.prepareStatement(sql)) {
//
//            int idx = 1;
//            ps.setString(idx++, month);
//            if (distributorType != null && !distributorType.isEmpty()) {
//                ps.setString(idx++, distributorType);
//            }
//
//            ResultSet rs = ps.executeQuery();
//            while (rs.next()) {
//                Map<String, Object> row = new HashMap<>();
//                row.put("name", rs.getString("name"));
//                row.put("type", rs.getString("dist_type"));
//
//                double credit = rs.getDouble("credit_amount");
//                double debit = rs.getDouble("debit_amount");
//                double balance = debit - credit;
//
//                row.put("credit_amount", credit);
//                row.put("debit_amount", debit);
//                row.put("balance", balance);
//                row.put("txn_date", rs.getDate("txn_date"));
//
//                totalPending += balance;
//                transactions.add(row);
//            }
//        } catch (SQLException e) {
//            e.printStackTrace();
//            throw new ServletException("Database error while fetching pending payments", e);
//        }
//
//        // 3. Set attributes and forward to JSP
//        request.setAttribute("transactions", transactions);
//        request.setAttribute("totalPending", totalPending);
//        request.setAttribute("selectedType", distributorType);
//        request.setAttribute("month", month);
//
//        request.getRequestDispatcher("pendingPayment.jsp").forward(request, response);
//    }
//}
@WebServlet("/pendingPayment")
public class PendingPaymentServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String month = request.getParameter("month");
        if (month == null || month.isEmpty()) {
            java.time.LocalDate today = java.time.LocalDate.now();
            month = today.getYear() + "-" + String.format("%02d", today.getMonthValue());
        }

        String sql = "SELECT d.id, d.name, d.dist_type, SUM(t.debit_amount - t.credit_amount) as pending, MAX(t.txn_date) as last_date " +
                     "FROM transactions t " +
                     "JOIN distributors d ON t.distributor_id=d.id " +
                     "WHERE DATE_FORMAT(t.txn_date, '%Y-%m') = ? " +
                     "GROUP BY d.id, d.name, d.dist_type " +
                     "HAVING pending > 0 " +
                     "ORDER BY pending DESC";

        List<Map<String,Object>> distributors = new ArrayList<>();
        double totalPending = 0.0;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, month);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Map<String,Object> row = new HashMap<>();
                row.put("id", rs.getInt("id"));
                row.put("name", rs.getString("name"));
                row.put("type", rs.getString("dist_type"));
                double pending = rs.getDouble("pending");
                row.put("pending", pending);
                row.put("lastDate", rs.getDate("last_date"));

                totalPending += pending;
                distributors.add(row);
            }

        } catch (SQLException e) {
            e.printStackTrace();
            throw new ServletException(e);
        }

        request.setAttribute("distributors", distributors);
        request.setAttribute("totalPending", totalPending);
        request.setAttribute("month", month);

        request.getRequestDispatcher("pendingPayment.jsp").forward(request, response);
    }
}
