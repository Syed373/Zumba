package com.zumba.dao;

import com.zumba.model.Participant;
import com.zumba.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * ParticipantDAO - handles all DB operations for the `participants` table.
 */
public class ParticipantDAO {

    // ── CREATE ───────────────────────────────────────────────────────────────
    public boolean addParticipant(Participant p) {
        String sql = "INSERT INTO participants (name, phone, email, bid) VALUES (?, ?, ?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, p.getName());
            ps.setString(2, p.getPhone());
            ps.setString(3, p.getEmail());
            ps.setInt(4, p.getBid());
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // ── READ (single) ────────────────────────────────────────────────────────
    public Participant getParticipantById(int pid) {
        String sql = "SELECT * FROM participants WHERE pid = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, pid);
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
    public List<Participant> getAllParticipants() {
        List<Participant> list = new ArrayList<>();
        String sql = "SELECT * FROM participants";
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

    // ── READ (by batch) ──────────────────────────────────────────────────────
    public List<Participant> getParticipantsByBatch(int bid) {
        List<Participant> list = new ArrayList<>();
        String sql = "SELECT * FROM participants WHERE bid = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, bid);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(mapRow(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    // ── UPDATE ───────────────────────────────────────────────────────────────
    public boolean updateParticipant(Participant p) {
        String sql = "UPDATE participants SET name=?, phone=?, email=?, bid=? WHERE pid=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, p.getName());
            ps.setString(2, p.getPhone());
            ps.setString(3, p.getEmail());
            ps.setInt(4, p.getBid());
            ps.setInt(5, p.getPid());
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // ── DELETE ───────────────────────────────────────────────────────────────
    public boolean deleteParticipant(int pid) {
        String sql = "DELETE FROM participants WHERE pid=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, pid);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // ── Helper ───────────────────────────────────────────────────────────────
    private Participant mapRow(ResultSet rs) throws SQLException {
        return new Participant(
            rs.getInt("pid"),
            rs.getString("name"),
            rs.getString("phone"),
            rs.getString("email"),
            rs.getInt("bid")
        );
    }
}