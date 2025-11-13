package com.trainapp.dao;


import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import com.trainapp.model.Voyage;

public class VoyageDAO {
    private static Connection getConnection() throws SQLException {
        return DriverManager.getConnection("jdbc:mysql://localhost:3306/nom_de_ta_base", "root", ""); // à adapter
    }

    public static void ajouterVoyage(Voyage v) {
        String sql = "INSERT INTO voyage (trajet_id, date_voyage) VALUES (?, ?)";
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, v.getTrajetId());
            stmt.setString(2, v.getDateVoyage());
            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static List<Voyage> listerVoyages() {
        List<Voyage> voyages = new ArrayList<>();
        String sql = "SELECT * FROM voyage";
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Voyage v = new Voyage(
                    rs.getInt("id"),
                    rs.getInt("trajet_id"),
                    rs.getString("date_voyage")
                );
                voyages.add(v);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return voyages;
    }

    public static void supprimerVoyage(int id) {
        String sql = "DELETE FROM voyage WHERE id = ?";
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void modifierVoyage(Voyage v) {
        String sql = "UPDATE voyage SET trajet_id = ?, date_voyage = ? WHERE id = ?";
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, v.getTrajetId());
            stmt.setString(2, v.getDateVoyage());
            stmt.setInt(3, v.getId());
            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
