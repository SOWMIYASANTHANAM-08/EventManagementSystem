package com.ems.dao;

import com.ems.db.DBConnection;
import java.sql.*;

public class ParticipantDAO {

    public void addParticipant(String name, String email) {
        try (Connection con = DBConnection.getConnection()) {
            String query = "INSERT INTO participants(name, email) VALUES (?, ?)";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, name);
            ps.setString(2, email);
            ps.executeUpdate();
            System.out.println("Participant Added!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}