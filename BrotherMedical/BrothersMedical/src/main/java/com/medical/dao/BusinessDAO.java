package com.medical.dao;

import com.medical.model.DailyBusiness;
import com.medical.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class BusinessDAO {

    
	public void addOrUpdateDailyBusiness(DailyBusiness db) throws SQLException {
	    String checkSql = "SELECT amount FROM daily_business WHERE biz_date = ?";
	    String insertSql = "INSERT INTO daily_business (biz_date, amount) VALUES (?, ?)";
	    String updateSql = "UPDATE daily_business SET amount = ? WHERE biz_date = ?";

	    try (Connection con = DBConnection.getConnection();
	         PreparedStatement psCheck = con.prepareStatement(checkSql)) {

	        psCheck.setDate(1, db.getBizDate());
	        ResultSet rs = psCheck.executeQuery();

	        if(rs.next()) {
	            // Update existing amount (overwrite or accumulate)
	            double existingAmount = rs.getDouble("amount");
	            double newAmount = db.getAmount(); // choose: overwrite or add
	            // For adding to existing:
	            // newAmount += existingAmount;

	            try (PreparedStatement psUpdate = con.prepareStatement(updateSql)) {
	                psUpdate.setDouble(1, newAmount);
	                psUpdate.setDate(2, db.getBizDate());
	                psUpdate.executeUpdate();
	            }
	        } else {
	            try (PreparedStatement psInsert = con.prepareStatement(insertSql)) {
	                psInsert.setDate(1, db.getBizDate());
	                psInsert.setDouble(2, db.getAmount());
	                psInsert.executeUpdate();
	            }
	        }
	    }
	}

	
	
    // Get daily business by date
    public DailyBusiness getDailyBusinessByDate(Date date) throws SQLException {
        DailyBusiness db = null;
        String sql = "SELECT * FROM daily_business WHERE biz_date=?";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setDate(1, date);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                db = new DailyBusiness(
                        rs.getInt("id"),
                        rs.getDate("biz_date"),
                        rs.getDouble("amount")
                );
            }
        }
        return db;
    }

    // Get total business for a given month
    public double getTotalBusinessForMonth(int year, int month) throws SQLException {
        double total = 0;
        String sql = "SELECT SUM(amount) AS total FROM daily_business WHERE YEAR(biz_date)=? AND MONTH(biz_date)=?";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, year);
            ps.setInt(2, month);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                total = rs.getDouble("total");
            }
        }
        return total;
    }
    
    public Map<String, Double> getMonthlyBusinessTotals(Date startDate, Date endDate) throws SQLException {
        Map<String, Double> totals = new HashMap<>();
        String earningSql = "SELECT SUM(amount) AS totalEarning FROM daily_business WHERE biz_date BETWEEN ? AND ?";
        String purchaseSql = "SELECT SUM(debit_amount) AS totalPurchase FROM transactions WHERE txn_date BETWEEN ? AND ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement psEarning = con.prepareStatement(earningSql);
             PreparedStatement psPurchase = con.prepareStatement(purchaseSql)) {

            // Total earning
            psEarning.setDate(1, startDate);
            psEarning.setDate(2, endDate);
            try (ResultSet rs = psEarning.executeQuery()) {
                if (rs.next()) totals.put("totalEarning", rs.getDouble("totalEarning"));
            }

            // Total purchase
            psPurchase.setDate(1, startDate);
            psPurchase.setDate(2, endDate);
            try (ResultSet rs = psPurchase.executeQuery()) {
                if (rs.next()) totals.put("totalPurchase", rs.getDouble("totalPurchase"));
            }
        }

        return totals;
    }


    // Get all daily business records for a given month
    public List<DailyBusiness> getBusinessRecordsByMonth(int year, int month) throws SQLException {
        List<DailyBusiness> list = new ArrayList<>();
        String sql = "SELECT * FROM daily_business WHERE YEAR(biz_date)=? AND MONTH(biz_date)=? ORDER BY biz_date ASC";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, year);
            ps.setInt(2, month);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                DailyBusiness db = new DailyBusiness(
                        rs.getInt("id"),
                        rs.getDate("biz_date"),
                        rs.getDouble("amount")
                );
                list.add(db);
            }
        }
        return list;
    }
}
