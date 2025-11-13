package com.example.dao;

import com.example.model.Fee;
import com.example.util.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class FeeDAO {
    public boolean save(Fee f) throws SQLException {
        String sql = "INSERT INTO fees(ticket_id, user_id, dept, sem, amount) VALUES (?,?,?,?,?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, f.getTicketId());
            ps.setInt(2, f.getUserId());
            ps.setString(3, f.getDept());
            ps.setString(4, f.getSem());
            ps.setDouble(5, f.getAmount());
            int affected = ps.executeUpdate();
            if (affected == 0) return false;
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) f.setId(rs.getInt(1));
            }
            return true;
        }
    }

    public List<Fee> findAll() throws SQLException {
        String sql = "SELECT * FROM fees ORDER BY paid_at DESC";
        List<Fee> list = new ArrayList<>();
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Fee f = new Fee();
                f.setId(rs.getInt("id"));
                f.setTicketId(rs.getString("ticket_id"));
                f.setUserId(rs.getInt("user_id"));
                f.setDept(rs.getString("dept"));
                f.setSem(rs.getString("sem"));
                f.setAmount(rs.getDouble("amount"));
                f.setPaidAt(rs.getTimestamp("paid_at"));
                list.add(f);
            }
        }
        return list;
    }

    public Fee findByTicket(String ticketId) throws SQLException {
        String sql = "SELECT * FROM fees WHERE ticket_id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, ticketId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Fee f = new Fee();
                    f.setId(rs.getInt("id"));
                    f.setTicketId(rs.getString("ticket_id"));
                    f.setUserId(rs.getInt("user_id"));
                    f.setDept(rs.getString("dept"));
                    f.setSem(rs.getString("sem"));
                    f.setAmount(rs.getDouble("amount"));
                    f.setPaidAt(rs.getTimestamp("paid_at"));
                    return f;
                }
                return null;
            }
        }
    }
}
