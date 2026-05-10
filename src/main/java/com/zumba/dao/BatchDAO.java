package com.zumba.dao;

import com.zumba.model.Batch;
import com.zumba.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * BatchDAO - handles all DB operations for the `batches` table.
 *
 * HOW IT CONNECTS:
 *   Each method opens a connection via DBConnection.getConnection(),
 *   runs a PreparedStatement, and closes the connection in a finally block.
 */
public class BatchDAO {

    // ── CREATE ───────────────────────────────────────────────────────────────
    public boolean addBatch(Batch batch) {
        String sql = "INSERT INTO batches (batch_name, timing, capacity) VALUES (?, ?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, batch.getBatchName());
            ps.setString(2, batch.getTiming());
            ps.setInt(3, batch.getCapacity());
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // ── READ (single) ────────────────────────────────────────────────────────
    public Batch getBatchById(int bid) {
        String sql = "SELECT * FROM batches WHERE bid = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, bid);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return mapRow(rs);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    // ── READ (all) ───────────────────────────────────────────────────────────
    public List<Batch> getAllBatches() {
        List<Batch> list = new ArrayList<>();
        String sql = "SELECT * FROM batches";
        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                list.add(mapRow(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    // ── UPDATE ───────────────────────────────────────────────────────────────
    public boolean updateBatch(Batch batch) {
        String sql = "UPDATE batches SET batch_name=?, timing=?, capacity=? WHERE bid=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, batch.getBatchName());
            ps.setString(2, batch.getTiming());
            ps.setInt(3, batch.getCapacity());
            ps.setInt(4, batch.getBid());
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // ── DELETE ───────────────────────────────────────────────────────────────
    public boolean deleteBatch(int bid) {
        String sql = "DELETE FROM batches WHERE bid=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, bid);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // ── Helper ───────────────────────────────────────────────────────────────
    private Batch mapRow(ResultSet rs) throws SQLException {
        return new Batch(
            rs.getInt("bid"),
            rs.getString("batch_name"),
            rs.getString("timing"),
            rs.getInt("capacity")
        );
    }
}