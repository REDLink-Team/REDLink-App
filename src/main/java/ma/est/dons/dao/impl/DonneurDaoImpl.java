package ma.est.dons.dao.impl;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import ma.est.dons.dao.ConnexionBD;
import ma.est.dons.dao.DonneurDao;
import ma.est.dons.model.Donneur;
import ma.est.dons.model.GroupeSanguin;
import ma.est.dons.model.Ville;

public class DonneurDaoImpl implements DonneurDao {
    @Override
    public List<Donneur> lister() throws SQLException {
        String sql = "SELECT d.*, v.nom AS ville_nom FROM donneur d "
                   + "JOIN ville v ON v.id = d.ville_id ORDER BY d.nom";
        List<Donneur> liste = new ArrayList<>();
        try (Connection c = ConnexionBD.ouvrir();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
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
        return liste;
    }

    @Override
    public void ajouter(Donneur d) throws SQLException {
        String sql = "INSERT INTO donneur (nom, telephone, groupe, ville_id, "
                   + "disponible) VALUES (?,?,?,?,?)";
        try (Connection c = ConnexionBD.ouvrir();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, d.getNom());
            ps.setString(2, d.getTelephone());
            ps.setString(3, d.getGroupe().getLibelle());
            ps.setInt(4, d.getVille().getId());
            ps.setBoolean(5, d.isDisponible());
            ps.executeUpdate();
        }
    }
}
