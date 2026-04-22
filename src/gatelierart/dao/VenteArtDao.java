package gatelierart.dao;

import gatelierart.connexion.Connexion;
import gatelierart.entities.Client;
import gatelierart.entities.Oeuvre;
import gatelierart.entities.VenteArt;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class VenteArtDao implements IDao<VenteArt> {

    private Connection conn = Connexion.getConnection();

    @Override
    public boolean create(VenteArt v) {
        try (PreparedStatement ps = conn.prepareStatement(
                "INSERT INTO VenteArt(oeuvre_id, client_id, dateVente) VALUES(?, ?, ?)")) {
            ps.setInt(1, v.getOeuvre().getId());
            ps.setInt(2, v.getClient().getId());
            ps.setDate(3, new java.sql.Date(v.getDateVente().getTime()));
            ps.executeUpdate();
            return true;
        } catch (SQLException e) { e.printStackTrace(); return false; }
    }

    @Override
    public boolean update(VenteArt v) {
        try (PreparedStatement ps = conn.prepareStatement(
                "UPDATE VenteArt SET oeuvre_id=?, client_id=?, dateVente=? WHERE id=?")) {
            ps.setInt(1, v.getOeuvre().getId());
            ps.setInt(2, v.getClient().getId());
            ps.setDate(3, new java.sql.Date(v.getDateVente().getTime()));
            ps.setInt(4, v.getId());
            ps.executeUpdate();
            return true;
        } catch (SQLException e) { e.printStackTrace(); return false; }
    }

    @Override
    public boolean delete(VenteArt v) {
        try (PreparedStatement ps = conn.prepareStatement("DELETE FROM VenteArt WHERE id=?")) {
            ps.setInt(1, v.getId());
            ps.executeUpdate();
            return true;
        } catch (SQLException e) { e.printStackTrace(); return false; }
    }

    @Override
    public List<VenteArt> findAll() {
        List<VenteArt> list = new ArrayList<>();
        try (Statement st = conn.createStatement()) {
            ResultSet rs = st.executeQuery("SELECT * FROM VenteArt");
            while (rs.next()) {
                list.add(new VenteArt(rs.getInt("id"),
                        new Oeuvre(rs.getInt("oeuvre_id"), "", "", "", 0),
                        new Client(rs.getInt("client_id"), "", ""),
                        rs.getDate("dateVente")));
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    @Override
    public VenteArt findById(int id) {
        try (PreparedStatement ps = conn.prepareStatement("SELECT * FROM VenteArt WHERE id=?")) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next())
                return new VenteArt(rs.getInt("id"),
                        new Oeuvre(rs.getInt("oeuvre_id"), "", "", "", 0),
                        new Client(rs.getInt("client_id"), "", ""),
                        rs.getDate("dateVente"));
        } catch (SQLException e) { e.printStackTrace(); }
        return null;
    }

    // 🔹 Suivi des ventes avec détails
    public List<VenteArt> findAllWithDetails() {
        List<VenteArt> list = new ArrayList<>();
        String sql = "SELECT v.id as vente_id, v.dateVente, " +
                     "o.id as oeuvre_id, o.titre, o.artiste, o.categorie, o.prix, " +
                     "c.id as client_id, c.nom, c.email " +
                     "FROM VenteArt v " +
                     "JOIN Oeuvre o ON v.oeuvre_id = o.id " +
                     "JOIN Client c ON v.client_id = c.id";
        try (Statement st = conn.createStatement()) {
            ResultSet rs = st.executeQuery(sql);
            while (rs.next()) {
                list.add(new VenteArt(rs.getInt("vente_id"),
                        new Oeuvre(rs.getInt("oeuvre_id"), rs.getString("titre"),
                                   rs.getString("artiste"), rs.getString("categorie"),
                                   rs.getDouble("prix")),
                        new Client(rs.getInt("client_id"), rs.getString("nom"), rs.getString("email")),
                        rs.getDate("dateVente")));
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    public void delete(int id) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }
}