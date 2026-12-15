package jdbc;

import java.sql.*;

public class Exos {
    public static final String URL = "jdbc:mysql://localhost:3306/bibliotheque";
    public static final String USER = "root";
    public static final String PASS = "";

    public static void main(String[] args) {
        try (Connection cnx = DriverManager.getConnection(URL, USER, PASS)) {
            System.out.println("Connexion réussie : " + cnx.isValid(2));
            afficherTous(cnx);

            int camus = rechercherParAuteur(cnx, "Albert Camus");
            System.out.println(camus + " livre(s)");

            try (PreparedStatement ps = cnx.prepareStatement(
                    "SELECT COUNT(*) FROM livres WHERE disponible = ?")) {
                ps.setBoolean(1, true);
                try (ResultSet rs = ps.executeQuery()) {
                    rs.next();
                    System.out.println("Disponibles : " + rs.getInt(1));
                }
            }

            rechercherParAuteurDangereux(cnx, "x' OR '1'='1");
            rechercherParAuteur(cnx, "x' OR '1'='1");
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    static void afficherTous(Connection cnx) throws SQLException {
        String sql = "SELECT id, titre, auteur, annee, disponible FROM livres ORDER BY id";
        try (PreparedStatement ps = cnx.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                System.out.println(rs.getInt("id") + " | "
                        + rs.getString("titre") + " | "
                        + rs.getString("auteur") + " | "
                        + rs.getInt("annee") + " | "
                        + (rs.getBoolean("disponible") ? "disponible" : "emprunté"));
            }
        }
    }

    static int rechercherParAuteur(Connection cnx, String auteur) throws SQLException {
        String sql = "SELECT titre FROM livres WHERE auteur = ?";
        int n = 0;
        try (PreparedStatement ps = cnx.prepareStatement(sql)) {
            ps.setString(1, auteur);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    System.out.println(rs.getString("titre"));
                    n++;
                }
            }
        }
        return n;
    }

    static int rechercherParAuteurDangereux(Connection cnx, String auteur) throws SQLException {
        String sql = "SELECT titre FROM livres WHERE auteur = '" + auteur + "'";
        int n = 0;
        try (Statement st = cnx.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                System.out.println(rs.getString("titre"));
                n++;
            }
        }
        return n;
    }
}
