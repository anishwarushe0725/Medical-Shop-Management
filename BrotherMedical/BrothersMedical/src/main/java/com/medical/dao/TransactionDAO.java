package com.medical.dao;

import com.medical.model.TransactionRecord;
import com.medical.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TransactionDAO {

    // Add a new transaction
	public void addTransaction(int distributorId, double credit, double debit, Date txnDate) throws SQLException {
        String sql = "INSERT INTO transactions(distributor_id, credit_amount, debit_amount, txn_date) VALUES(?,?,?,?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, distributorId);
            ps.setDouble(2, credit);
            ps.setDouble(3, debit);
            ps.setDate(4, txnDate);
            ps.executeUpdate();
        }
    }

    // Get transactions for a specific distributor
    public List<TransactionRecord> getByDistributorId(int distributorId) throws SQLException {
        List<TransactionRecord> list = new ArrayList<>();
        String sql = "SELECT * FROM transactions WHERE distributor_id=? ORDER BY txn_date DESC";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, distributorId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                TransactionRecord tr = new TransactionRecord(
                        rs.getInt("id"),
                        rs.getInt("distributor_id"),
                        rs.getDouble("credit_amount"),
                        rs.getDouble("debit_amount"),
                        rs.getDate("txn_date")
                );
                list.add(tr);
            }
        }
        return list;
    }

    // Get pending payments for a distributor type within a date range
    public List<Map<String, Object>> getPendingPayments(String type, Date startDate, Date endDate) throws SQLException {
        List<Map<String, Object>> list = new ArrayList<>();
        String sql = "SELECT d.id, d.name, d.dist_type, t.credit_amount, t.debit_amount, t.txn_date " +
                     "FROM transactions t " +
                     "JOIN distributors d ON t.distributor_id = d.id " +
                     "WHERE (? IS NULL OR d.dist_type = ?) AND t.txn_date BETWEEN ? AND ? " +
                     "ORDER BY t.txn_date DESC";

        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, type);
            ps.setString(2, type);
            ps.setDate(3, startDate);
            ps.setDate(4, endDate);

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Map<String, Object> map = new HashMap<>();
                map.put("distributorId", rs.getInt("id"));
                map.put("name", rs.getString("name"));
                map.put("distType", rs.getString("dist_type"));
                map.put("creditAmount", rs.getDouble("credit_amount"));
                map.put("debitAmount", rs.getDouble("debit_amount"));
                map.put("balance", rs.getDouble("debit_amount") - rs.getDouble("credit_amount"));
                map.put("txnDate", rs.getDate("txn_date"));
                list.add(map);
            }
        }
        return list;
    }

    // Get total pending balance for a distributor type in a date range
    public double getTotalPending(String type, Date startDate, Date endDate) throws SQLException {
        double totalPending = 0;
        String sql = "SELECT SUM(debit_amount - credit_amount) AS total_pending " +
                     "FROM transactions t " +
                     "JOIN distributors d ON t.distributor_id = d.id " +
                     "WHERE (? IS NULL OR d.dist_type=?) AND t.txn_date BETWEEN ? AND ?";

        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, type);
            ps.setString(2, type);
            ps.setDate(3, startDate);
            ps.setDate(4, endDate);

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                totalPending = rs.getDouble("total_pending");
            }
        }
        return totalPending;
    }

    // Get transactions for a specific month
    public List<TransactionRecord> getTransactionsByMonth(int year, int month) throws SQLException {
        List<TransactionRecord> list = new ArrayList<>();
        String sql = "SELECT * FROM transactions WHERE YEAR(txn_date)=? AND MONTH(txn_date)=? ORDER BY txn_date DESC";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, year);
            ps.setInt(2, month);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                TransactionRecord tr = new TransactionRecord(
                        rs.getInt("id"),
                        rs.getInt("distributor_id"),
                        rs.getDouble("credit_amount"),
                        rs.getDouble("debit_amount"),
                        rs.getDate("txn_date")
                );
                list.add(tr);
            }
        }
        return list;
    }
}
