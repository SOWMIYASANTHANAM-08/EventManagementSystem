package com.ems.dao;

import com.ems.db.DBConnection;
import java.sql.*;

public class RegistrationDAO {

    public void register(int eventId, int participantId) {
        try (Connection con = DBConnection.getConnection()) {
            String query = "INSERT INTO registrations(event_id, participant_id) VALUES (?, ?)";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, eventId);
            ps.setInt(2, participantId);
            ps.executeUpdate();
            System.out.println("Registration Successful!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}