package hei.DAO;
import hei.modele.Marque;
import hei.modele.VenduParMarque;
import hei.modele.VenduParModele;
import hei.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class DataRetriever {
    public List<VenduParMarque> getVenduParMarque() {
        List<VenduParMarque> vendu = new ArrayList<>();
        DBConnection dbConnection = new DBConnection();
        String sql = """
                SELECT mv.marque, SUM(v.quantite) AS nbrePiece
                FROM vente v
                JOIN piece_auto pa ON v.id_piece_auto = pa.id
                JOIN modele_voiture mv ON pa.id_modele_voiture = mv.id
                GROUP BY mv.marque;
                """;
        try (Connection connection = dbConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql);
             ResultSet rs = preparedStatement.executeQuery()) {
            while (rs.next()) {
                VenduParMarque venduParMarque = new VenduParMarque();
                venduParMarque.setMarque(Marque.valueOf(rs.getString("marque")));
                venduParMarque.setNbVendu(rs.getInt("nbrePiece"));
                vendu.add(venduParMarque);
            }
            return vendu;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public VenduParModele getVenduParModele() {
        VenduParModele vendu = new VenduParModele();
        DBConnection dbConnection = new DBConnection();
        String sql = """
                SELECT
                    SUM(CASE WHEN mv.modele = 'GETZ' THEN v.quantite ELSE 0 END) AS GETZ,
                    SUM(CASE WHEN mv.modele = 'PRIDE' THEN v.quantite ELSE 0 END) AS PRIDE,
                    SUM(CASE WHEN mv.modele = 'LACETTI' THEN v.quantite ELSE 0 END) AS LACETTI
                FROM vente v
                JOIN piece_auto pa ON v.id_piece_auto = pa.id
                JOIN modele_voiture mv ON pa.id_modele_voiture = mv.id;
                """;
        try (Connection connection = dbConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql);
             ResultSet rs = preparedStatement.executeQuery()) {
            while (rs.next()) {
                vendu.setGETZ(rs.getInt("GETZ"));
                vendu.setPRIDE(rs.getInt("PRIDE"));
                vendu.setLACETTI(rs.getInt("LACETTI"));
            }
            return vendu;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
    public Double getVenduParKia() {
        DBConnection dbConnection = new DBConnection();
        String sql = """
                SELECT SUM(v.quantite * pa.prix) AS prixTotalKIA
                FROM vente v
                JOIN piece_auto pa ON v.id_piece_auto = pa.id
                JOIN modele_voiture mv ON pa.id_modele_voiture = mv.id
                WHERE mv.marque = 'KIA';
                """;
        try (Connection connection = dbConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql);
             ResultSet rs = preparedStatement.executeQuery()) {
            while (rs.next()) {
                return rs.getDouble("prixTotalKIA");
            }
            return 0.0;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}