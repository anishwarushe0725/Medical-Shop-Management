package com.medical.dao;

import com.medical.model.Distributor;
import com.medical.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DistributorDAO {

    // Add a new distributor
    public void addDistributor(Distributor d) throws SQLException {
        String sql = "INSERT INTO distributors (name, dist_type, contact, address) VALUES (?,?,?,?)";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, d.getName());
            ps.setString(2, d.getDistType());
            ps.setString(3, d.getContact());
            ps.setString(4, d.getAddress());
            ps.executeUpdate();
        }
    }

    // Get all distributors of a specific type
    public List<Distributor> getByType(String type) throws SQLException {
        List<Distributor> list = new ArrayList<>();
        String sql = "SELECT * FROM distributors WHERE dist_type = ?";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, type);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Distributor d = new Distributor();
                d.setId(rs.getInt("id"));
                d.setName(rs.getString("name"));
                d.setDistType(rs.getString("dist_type"));
                d.setContact(rs.getString("contact"));
                d.setAddress(rs.getString("address"));
                list.add(d);
            }
        }
        return list;
    }

    public List<Distributor> getAllDistributors() throws SQLException {
        List<Distributor> list = new ArrayList<>();
        String sql = "SELECT * FROM distributors";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Distributor d = new Distributor();
                d.setId(rs.getInt("id"));
                d.setName(rs.getString("name"));
                d.setDistType(rs.getString("dist_type"));
                d.setContact(rs.getString("contact"));
                d.setAddress(rs.getString("address"));
                list.add(d);
            }
        }
        return list;
    }

    
    // Get distributor by ID
    public Distributor getById(int id) throws SQLException {
        Distributor d = null;
        String sql = "SELECT * FROM distributors WHERE id = ?";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                d = new Distributor();
                d.setId(rs.getInt("id"));
                d.setName(rs.getString("name"));
                d.setDistType(rs.getString("dist_type"));
                d.setContact(rs.getString("contact"));
                d.setAddress(rs.getString("address"));
            }
        }
        return d;
    }

    // Delete distributor by ID
    public void deleteById(int id) throws SQLException {
        String sql = "DELETE FROM distributors WHERE id=?";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    // Get all distributors
    public List<Distributor> getAll() throws SQLException {
        List<Distributor> list = new ArrayList<>();
        String sql = "SELECT * FROM distributors ORDER BY name ASC";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Distributor d = new Distributor(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("dist_type"),
                        rs.getString("contact"),
                        rs.getString("address")
                );
                list.add(d);
            }
        }
        return list;
    }

    // Update distributor details
    public void updateDistributor(Distributor d) throws SQLException {
        String sql = "UPDATE distributors SET name=?, dist_type=?, contact=?, address=? WHERE id=?";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, d.getName());
            ps.setString(2, d.getDistType());
            ps.setString(3, d.getContact());
            ps.setString(4, d.getAddress());
            ps.setInt(5, d.getId());
            ps.executeUpdate();
        }
    }
}
