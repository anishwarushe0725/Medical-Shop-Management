package com.medical.servlet;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.medical.util.DBConnection;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/pendingPaymentDetails")
public class PendingPaymentDetailsServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int distributorId = Integer.parseInt(request.getParameter("distributorId"));
        String month = request.getParameter("month");

        String sql = "SELECT txn_date, debit_amount, credit_amount, (debit_amount - credit_amount) as balance " +
                     "FROM transactions " +
                     "WHERE distributor_id=? AND DATE_FORMAT(txn_date, '%Y-%m')=? " +
                     "ORDER BY txn_date";

        List<Map<String,Object>> transactions = new ArrayList<>();
        double totalPending = 0.0;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, distributorId);
            ps.setString(2, month);
            ResultSet rs = ps.executeQuery();

            while(rs.next()){
                Map<String,Object> row = new HashMap<>();
                row.put("txn_date", rs.getDate("txn_date"));
                row.put("debit_amount", rs.getDouble("debit_amount"));
                row.put("credit_amount", rs.getDouble("credit_amount"));
                row.put("balance", rs.getDouble("balance"));

                totalPending += rs.getDouble("balance");
                transactions.add(row);
            }
        } catch (SQLException e) {
            e.printStackTrace();
            throw new ServletException(e);
        }

        request.setAttribute("transactions", transactions);
        request.setAttribute("totalPending", totalPending);
        request.setAttribute("month", month);

        request.getRequestDispatcher("pendingPaymentDetails.jsp").forward(request, response);
    }
}

