package jdbc;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class LivreDao {
    public List<Livre> findAll() {
        String sql = "SELECT id, titre, auteur, annee, disponible FROM livres ORDER BY id";
        try (Connection cnx = Database.getConnection();
             PreparedStatement ps = cnx.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            List<Livre> livres = new ArrayList<>();
            while (rs.next()) livres.add(versLivre(rs));
            return livres;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public Optional<Livre> findById(int id) {
        String sql = "SELECT id, titre, auteur, annee, disponible FROM livres WHERE id = ?";
        try (Connection cnx = Database.getConnection();
             PreparedStatement ps = cnx.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? Optional.of(versLivre(rs)) : Optional.empty();
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public List<Livre> findByAuteur(String auteur) {
        String sql = "SELECT id, titre, auteur, annee, disponible FROM livres WHERE auteur = ?";
        try (Connection cnx = Database.getConnection();
             PreparedStatement ps = cnx.prepareStatement(sql)) {
            ps.setString(1, auteur);
            try (ResultSet rs = ps.executeQuery()) {
                List<Livre> livres = new ArrayList<>();
                while (rs.next()) livres.add(versLivre(rs));
                return livres;
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void ajouter(Livre livre) {
        String sql = "INSERT INTO livres(titre, auteur, annee, disponible) VALUES (?, ?, ?, ?)";
        try (Connection cnx = Database.getConnection();
             PreparedStatement ps = cnx.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, livre.getTitre());
            ps.setString(2, livre.getAuteur());
            ps.setInt(3, livre.getAnnee());
            ps.setBoolean(4, livre.isDisponible());
            ps.executeUpdate();
            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) livre.setId(keys.getInt(1));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public boolean modifierDisponibilite(int id, boolean disponible) {
        String sql = "UPDATE livres SET disponible = ? WHERE id = ?";
        try (Connection cnx = Database.getConnection();
             PreparedStatement ps = cnx.prepareStatement(sql)) {
            ps.setBoolean(1, disponible);
            ps.setInt(2, id);
            return ps.executeUpdate() == 1;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public boolean supprimer(int id) {
        String sql = "DELETE FROM livres WHERE id = ?";
        try (Connection cnx = Database.getConnection();
             PreparedStatement ps = cnx.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() == 1;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    private Livre versLivre(ResultSet rs) throws SQLException {
        return new Livre(
                rs.getInt("id"),
                rs.getString("titre"),
                rs.getString("auteur"),
                rs.getInt("annee"),
                rs.getBoolean("disponible")
        );
    }
}
