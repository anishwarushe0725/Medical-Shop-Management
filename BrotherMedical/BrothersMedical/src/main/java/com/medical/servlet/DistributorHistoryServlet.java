package com.medical.servlet;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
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

@WebServlet("/distributorHistory")
public class DistributorHistoryServlet extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        String id = req.getParameter("id");
        String month = req.getParameter("month");

        List<Map<String,Object>> history = new ArrayList<>();

        try(Connection con = DBConnection.getConnection()){
            String sql = "SELECT txn_date, debit_amount FROM transactions WHERE distributor_id=? AND DATE_FORMAT(txn_date, '%Y-%m')=? ORDER BY txn_date";
            try(PreparedStatement ps = con.prepareStatement(sql)){
                ps.setInt(1, Integer.parseInt(id));
                ps.setString(2, month);
                ResultSet rs = ps.executeQuery();
                while(rs.next()){
                    Map<String,Object> row = new HashMap<>();
                    row.put("date", rs.getDate("txn_date"));
                    row.put("amount", rs.getDouble("debit_amount"));
                    history.add(row);
                }
            }
        } catch(Exception e){ throw new ServletException(e); }

        req.setAttribute("history", history);
        req.getRequestDispatcher("distributorHistory.jsp").forward(req, res);
    }
}

