//package com.medical.servlet;
//
//import com.medical.util.DBConnection;
//
//import jakarta.servlet.ServletException;
//import jakarta.servlet.annotation.WebServlet;
//import jakarta.servlet.http.HttpServlet;
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpServletResponse;
//
//import java.io.IOException;
//import java.sql.Connection;
//import java.sql.PreparedStatement;
//import java.sql.ResultSet;
//import java.sql.SQLException;
//import java.util.*;
//
//@WebServlet("/totalBusiness")
//public class TotalBusinessServlet extends HttpServlet {
//    private static final long serialVersionUID = 1L;
//
//    @Override
//    protected void doGet(HttpServletRequest request, HttpServletResponse response)
//            throws ServletException, IOException {
//
//        String month = request.getParameter("month");
//        if (month == null || month.isEmpty()) {
//            java.time.LocalDate today = java.time.LocalDate.now();
//            month = today.getYear() + "-" + String.format("%02d", today.getMonthValue());
//        }
//
//        List<Map<String,Object>> dailyBusiness = new ArrayList<>();
//        List<Map<String,Object>> purchases = new ArrayList<>();
//        List<Map<String,Object>> spends = new ArrayList<>();
//        List<Map<String,Object>> savings = new ArrayList<>();
//
//        double totalDailyBusiness = 0.0;
//        double totalPurchase = 0.0;
//        double totalSpend = 0.0;
//        double totalSaving = 0.0;
//        double totalProfit = 0.0;
//
//        try (Connection con = DBConnection.getConnection()) {
//
//            // Daily Business
//            String dailyBizSql = "SELECT biz_date, amount FROM daily_business WHERE DATE_FORMAT(biz_date, '%Y-%m')=? ORDER BY biz_date";
//            try (PreparedStatement ps = con.prepareStatement(dailyBizSql)) {
//                ps.setString(1, month);
//                ResultSet rs = ps.executeQuery();
//                while (rs.next()) {
//                    Map<String,Object> row = new HashMap<>();
//                    java.sql.Date date = rs.getDate("biz_date");
//                    double amount = rs.getDouble("amount");
//                    row.put("date", date);
//                    row.put("amount", amount);
//                    totalDailyBusiness += amount;
//                    dailyBusiness.add(row);
//                }
//            }
//
//            // Purchases (transactions)
//            String purchaseSql = "SELECT t.txn_date, t.debit_amount, d.name, d.dist_type " +
//                                 "FROM transactions t JOIN distributors d ON t.distributor_id=d.id " +
//                                 "WHERE DATE_FORMAT(t.txn_date, '%Y-%m')=? ORDER BY t.txn_date";
//            try (PreparedStatement ps = con.prepareStatement(purchaseSql)) {
//                ps.setString(1, month);
//                ResultSet rs = ps.executeQuery();
//                while (rs.next()) {
//                    Map<String,Object> row = new HashMap<>();
//                    row.put("date", rs.getDate("txn_date"));
//                    row.put("amount", rs.getDouble("debit_amount"));
//                    row.put("distributorName", rs.getString("name"));
//                    row.put("distributorType", rs.getString("dist_type"));
//                    totalPurchase += rs.getDouble("debit_amount");
//                    purchases.add(row);
//                }
//            }
//
//            // Other Expenses
//            String spendSql = "SELECT spend_date, spend_where, amount FROM other_expenses WHERE DATE_FORMAT(spend_date, '%Y-%m')=? ORDER BY spend_date";
//            try (PreparedStatement ps = con.prepareStatement(spendSql)) {
//                ps.setString(1, month);
//                ResultSet rs = ps.executeQuery();
//                while (rs.next()) {
//                    Map<String,Object> row = new HashMap<>();
//                    row.put("date", rs.getDate("spend_date"));
//                    row.put("spendWhere", rs.getString("spend_where"));
//                    row.put("amount", rs.getDouble("amount"));
//                    totalSpend += rs.getDouble("amount");
//                    spends.add(row);
//                }
//            }
//
//            // Savings
//            String savingSql = "SELECT bank_name, amount, created_at FROM savings WHERE DATE_FORMAT(created_at, '%Y-%m')=? ORDER BY created_at";
//            try (PreparedStatement ps = con.prepareStatement(savingSql)) {
//                ps.setString(1, month);
//                ResultSet rs = ps.executeQuery();
//                while (rs.next()) {
//                    Map<String,Object> row = new HashMap<>();
//                    row.put("date", rs.getDate("created_at"));
//                    row.put("bankName", rs.getString("bank_name"));
//                    row.put("amount", rs.getDouble("amount"));
//                    totalSaving += rs.getDouble("amount");
//                    savings.add(row);
//                }
//            }
//
//        } catch (SQLException e) {
//            e.printStackTrace();
//            throw new ServletException(e);
//        }
//        
//        totalProfit = totalDailyBusiness - (totalPurchase + totalSpend);
//
//        request.setAttribute("selectedMonth", month);
//        request.setAttribute("dailyBusiness", dailyBusiness);
//        request.setAttribute("purchases", purchases);
//        request.setAttribute("spends", spends);
//        request.setAttribute("savings", savings);
//
//        request.setAttribute("totalDailyBusiness", totalDailyBusiness);
//        request.setAttribute("totalPurchase", totalPurchase);
//        request.setAttribute("totalSpendAmount", totalSpend);
//        request.setAttribute("totalSavingAmount", totalSaving);
//        request.setAttribute("totalProfit", totalProfit);
//
//        request.getRequestDispatcher("totalBusiness.jsp").forward(request, response);
//    }
//}
//

package com.medical.servlet;

import com.medical.util.DBConnection;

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

@WebServlet("/totalBusiness")
public class TotalBusinessServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String month = request.getParameter("month");
        if (month == null || month.isEmpty()) {
            java.time.LocalDate today = java.time.LocalDate.now();
            month = today.getYear() + "-" + String.format("%02d", today.getMonthValue());
        }

        List<Map<String,Object>> dailyBusiness = new ArrayList<>();
        List<Map<String,Object>> purchases = new ArrayList<>();
        List<Map<String,Object>> spends = new ArrayList<>();
        List<Map<String,Object>> savings = new ArrayList<>();

        double totalDailyBusiness = 0.0;
        double totalPurchase = 0.0;
        double totalSpend = 0.0;
        double totalSaving = 0.0;
        double totalProfit = 0.0;

        try (Connection con = DBConnection.getConnection()) {

            //  Daily Business
            String dailyBizSql = "SELECT biz_date, amount FROM daily_business " +
                                 "WHERE DATE_FORMAT(biz_date, '%Y-%m')=? ORDER BY biz_date";
            try (PreparedStatement ps = con.prepareStatement(dailyBizSql)) {
                ps.setString(1, month);
                ResultSet rs = ps.executeQuery();
                while (rs.next()) {
                    Map<String,Object> row = new HashMap<>();
                    java.sql.Date date = rs.getDate("biz_date");
                    double amount = rs.getDouble("amount");
                    row.put("date", date);
                    row.put("amount", amount);
                    totalDailyBusiness += amount;
                    dailyBusiness.add(row);
                }
            }

            // Purchases Summary (by distributor)
            String purchaseSummarySql = "SELECT d.id, d.name, d.dist_type, " +
                                        "SUM(t.debit_amount) AS total_amount " +
                                        "FROM transactions t " +
                                        "JOIN distributors d ON t.distributor_id=d.id " +
                                        "WHERE DATE_FORMAT(t.txn_date, '%Y-%m')=? " +
                                        "GROUP BY d.id, d.name, d.dist_type " +
                                        "ORDER BY d.name";
            try (PreparedStatement ps = con.prepareStatement(purchaseSummarySql)) {
                ps.setString(1, month);
                ResultSet rs = ps.executeQuery();
                while (rs.next()) {
                    Map<String,Object> row = new HashMap<>();
                    row.put("id", rs.getInt("id"));  // keep distributor ID for drill-down
                    row.put("distributorName", rs.getString("name"));
                    row.put("distributorType", rs.getString("dist_type"));
                    row.put("amount", rs.getDouble("total_amount"));
                    totalPurchase += rs.getDouble("total_amount");
                    purchases.add(row);
                }
            }

            //  Other Expenses
            String spendSql = "SELECT spend_date, spend_where, amount " +
                              "FROM other_expenses WHERE DATE_FORMAT(spend_date, '%Y-%m')=? ORDER BY spend_date";
            try (PreparedStatement ps = con.prepareStatement(spendSql)) {
                ps.setString(1, month);
                ResultSet rs = ps.executeQuery();
                while (rs.next()) {
                    Map<String,Object> row = new HashMap<>();
                    row.put("date", rs.getDate("spend_date"));
                    row.put("spendWhere", rs.getString("spend_where"));
                    row.put("amount", rs.getDouble("amount"));
                    totalSpend += rs.getDouble("amount");
                    spends.add(row);
                }
            }

            //  Savings Summary (by bank)
            String savingSummarySql = "SELECT bank_name, SUM(amount) AS total_amount " +
                    "FROM savings WHERE DATE_FORMAT(created_at, '%Y-%m')=? " +
                    "GROUP BY bank_name ORDER BY bank_name";
		try (PreparedStatement ps = con.prepareStatement(savingSummarySql)) {
		ps.setString(1, month);
		ResultSet rs = ps.executeQuery();
		while (rs.next()) {
		  Map<String,Object> row = new HashMap<>();
		  row.put("bankName", rs.getString("bank_name"));
		  row.put("amount", rs.getDouble("total_amount"));
		  totalSaving += rs.getDouble("total_amount");
		  savings.add(row);
		}
		}


        } catch (SQLException e) {
            e.printStackTrace();
            throw new ServletException(e);
        }

        //  Profit calculation
        totalProfit = totalDailyBusiness - (totalPurchase + totalSpend);

        // set attributes
        request.setAttribute("selectedMonth", month);
        request.setAttribute("dailyBusiness", dailyBusiness);
        request.setAttribute("purchases", purchases);
        request.setAttribute("spends", spends);
        request.setAttribute("savings", savings);

        request.setAttribute("totalDailyBusiness", totalDailyBusiness);
        request.setAttribute("totalPurchase", totalPurchase);
        request.setAttribute("totalSpendAmount", totalSpend);
        request.setAttribute("totalSavingAmount", totalSaving);
        request.setAttribute("totalProfit", totalProfit);

        request.getRequestDispatcher("totalBusiness.jsp").forward(request, response);
    }
}
