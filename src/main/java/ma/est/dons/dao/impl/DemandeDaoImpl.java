package ma.est.dons.dao.impl;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import ma.est.dons.dao.ConnexionBD;
import ma.est.dons.dao.DemandeDao;
import ma.est.dons.model.Demande;
import ma.est.dons.model.Donneur;
import ma.est.dons.model.GroupeSanguin;
import ma.est.dons.model.Ville;

public class DemandeDaoImpl implements DemandeDao {

    @Override
    public int ajouter(Demande d) throws SQLException {
        String sql = "INSERT INTO demande (nom_demandeur, telephone, groupe, "
                   + "ville_id, date_demande) VALUES (?,?,?,?,CURDATE())";
        try (Connection c = ConnexionBD.ouvrir();
             PreparedStatement ps = c.prepareStatement(sql,
                     Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, d.getNomDemandeur());
            ps.setString(2, d.getTelephone());
            ps.setString(3, d.getGroupe().getLibelle());
            ps.setInt(4, d.getVille().getId());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                rs.next();
                return rs.getInt(1);
            }
        }
    }

    @Override
    public Demande trouver(int id) throws SQLException {
        String sql = "SELECT * FROM demande WHERE id=?";
        try (Connection c = ConnexionBD.ouvrir();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) return null;
                Ville v = new Ville();
                v.setId(rs.getInt("ville_id"));
                Demande d = new Demande();
                d.setId(rs.getInt("id"));
                d.setNomDemandeur(rs.getString("nom_demandeur"));
                d.setTelephone(rs.getString("telephone"));
                d.setGroupe(GroupeSanguin.depuis(rs.getString("groupe")));
                d.setVille(v);
                return d;
            }
        }
    }

    @Override
    public List<Donneur> donneursEligibles(Demande demande) throws SQLException {
        String sql = "SELECT d.*, v.nom AS ville_nom "
                   + "FROM donneur d JOIN ville v ON v.id = d.ville_id "
                   + "WHERE d.groupe = ? AND d.ville_id = ? AND d.disponible = TRUE "
                   + "AND NOT EXISTS (SELECT 1 FROM don x WHERE x.donneur_id = d.id "
                   + "AND x.date_don > CURDATE() - INTERVAL 3 MONTH)";
        List<Donneur> liste = new ArrayList<>();
        try (Connection c = ConnexionBD.ouvrir();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, demande.getGroupe().getLibelle());
            ps.setInt(2, demande.getVille().getId());
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Ville v = new Ville();
                    v.setId(rs.getInt("ville_id"));
                    v.setNom(rs.getString("ville_nom"));
                    Donneur d = new Donneur();
                    d.setId(rs.getInt("id"));
                    d.setNom(rs.getString("nom"));
                    d.setTelephone(rs.getString("telephone"));
                    d.setGroupe(GroupeSanguin.depuis(rs.getString("groupe")));
                    d.setVille(v);
                    d.setDisponible(rs.getBoolean("disponible"));
                    liste.add(d);
                }
            }
        }
        return liste;
    }
}
