package com.ems.dao;

import com.ems.db.DBConnection;
import java.sql.*;

public class EventDAO {

    public void addEvent(String name, String date, String location) {
        try (Connection con = DBConnection.getConnection()) {
            String query = "INSERT INTO events(name, date, location) VALUES (?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, name);
            ps.setString(2, date);
            ps.setString(3, location);
            ps.executeUpdate();
            System.out.println("Event Added Successfully!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void viewEvents() {
        try (Connection con = DBConnection.getConnection()) {
            ResultSet rs = con.createStatement().executeQuery("SELECT * FROM events");
            while (rs.next()) {
                System.out.println(rs.getInt("id") + " | " +
                        rs.getString("name") + " | " +
                        rs.getString("date") + " | " +
                        rs.getString("location"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}