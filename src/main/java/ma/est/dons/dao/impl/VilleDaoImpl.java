package ma.est.dons.dao.impl;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import ma.est.dons.dao.ConnexionBD;
import ma.est.dons.dao.VilleDao;
import ma.est.dons.model.Ville;

public class VilleDaoImpl implements VilleDao {
    @Override
    public List<Ville> lister() throws SQLException {
        String sql = "SELECT id, nom FROM ville ORDER BY nom";
        List<Ville> liste = new ArrayList<>();
        try (Connection c = ConnexionBD.ouvrir();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Ville v = new Ville();
                v.setId(rs.getInt("id"));
                v.setNom(rs.getString("nom"));
                liste.add(v);
            }
        }
        return liste;
    }
}
