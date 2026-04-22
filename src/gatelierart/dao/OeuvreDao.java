package gatelierart.dao;

import gatelierart.entities.Oeuvre;
import gatelierart.connexion.Connexion;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class OeuvreDao implements IDao<Oeuvre> {

    private Connection conn = Connexion.getConnection();

    @Override
    public boolean create(Oeuvre o) {
        String sql = "INSERT INTO Oeuvre(titre, artiste, categorie, prix) VALUES (?, ?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, o.getTitre());
            ps.setString(2, o.getArtiste());
            ps.setString(3, o.getCategorie());
            ps.setDouble(4, o.getPrix());
            ps.executeUpdate();
            return true;
        } catch (SQLException e) { e.printStackTrace(); return false; }
    }

    @Override
    public boolean delete(Oeuvre o) {
        String sql = "DELETE FROM Oeuvre WHERE id=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, o.getId());
            ps.executeUpdate();
            return true;
        } catch (SQLException e) { e.printStackTrace(); return false; }
    }

    @Override
    public boolean update(Oeuvre o) {
        String sql = "UPDATE Oeuvre SET titre=?, artiste=?, categorie=?, prix=? WHERE id=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, o.getTitre());
            ps.setString(2, o.getArtiste());
            ps.setString(3, o.getCategorie());
            ps.setDouble(4, o.getPrix());
            ps.setInt(5, o.getId());
            ps.executeUpdate();
            return true;
        } catch (SQLException e) { e.printStackTrace(); return false; }
    }

    @Override
    public List<Oeuvre> findAll() {
        List<Oeuvre> list = new ArrayList<>();
        String sql = "SELECT * FROM Oeuvre";
        try (Statement st = conn.createStatement()) {
            ResultSet rs = st.executeQuery(sql);
            while (rs.next()) {
                list.add(new Oeuvre(rs.getInt("id"), rs.getString("titre"),
                        rs.getString("artiste"), rs.getString("categorie"), rs.getDouble("prix")));
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    @Override
    public Oeuvre findById(int id) {
        String sql = "SELECT * FROM Oeuvre WHERE id=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next())
                return new Oeuvre(rs.getInt("id"), rs.getString("titre"),
                        rs.getString("artiste"), rs.getString("categorie"), rs.getDouble("prix"));
        } catch (SQLException e) { e.printStackTrace(); }
        return null;
    }

    // 🔹 Filtrage
    public List<Oeuvre> findByArtiste(String artiste) {
        List<Oeuvre> list = new ArrayList<>();
        String sql = "SELECT * FROM Oeuvre WHERE artiste LIKE ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, "%" + artiste + "%");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new Oeuvre(rs.getInt("id"), rs.getString("titre"),
                        rs.getString("artiste"), rs.getString("categorie"), rs.getDouble("prix")));
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    public List<Oeuvre> findByCategorie(String categorie) {
        List<Oeuvre> list = new ArrayList<>();
        String sql = "SELECT * FROM Oeuvre WHERE categorie LIKE ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, "%" + categorie + "%");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new Oeuvre(rs.getInt("id"), rs.getString("titre"),
                        rs.getString("artiste"), rs.getString("categorie"), rs.getDouble("prix")));
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    // 🔹 Top artistes
    public List<String> topArtistes() {
        List<String> list = new ArrayList<>();
        String sql = "SELECT artiste, COUNT(*) AS nbVentes " +
                     "FROM Oeuvre o JOIN VenteArt v ON o.id = v.oeuvre_id " +
                     "GROUP BY artiste " +
                     "ORDER BY nbVentes DESC";
        try (Statement st = conn.createStatement()) {
            ResultSet rs = st.executeQuery(sql);
            while (rs.next()) {
                list.add(rs.getString("artiste") + " (" + rs.getInt("nbVentes") + " ventes)");
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    public void delete(int id) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }
}