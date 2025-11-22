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

@WebServlet("/bankHistory")
public class BankHistoryServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String bankName = request.getParameter("bankName");
        String month = request.getParameter("month");

        if (bankName == null || month == null) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Missing bankName or month");
            return;
        }

        List<Map<String,Object>> history = new ArrayList<>();

        try (Connection con = DBConnection.getConnection()) {
            String sql = "SELECT created_at, amount " +
                         "FROM savings " +
                         "WHERE bank_name=? " +      // only filter by bank_name
                         "ORDER BY created_at";       // get all transactions, no aggregation
            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setString(1, bankName);
                ResultSet rs = ps.executeQuery();
                while (rs.next()) {
                    Map<String,Object> row = new HashMap<>();
                    row.put("date", rs.getTimestamp("created_at"));  // use timestamp to show time also
                    row.put("amount", rs.getDouble("amount"));
                    history.add(row);
                }
            }
        } catch (SQLException e) {
            throw new ServletException(e);
        }

        request.setAttribute("bankName", bankName);
        request.setAttribute("month", month);
        request.setAttribute("history", history);

        request.getRequestDispatcher("bankHistory.jsp").forward(request, response);
    }
}
