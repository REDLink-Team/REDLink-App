package ma.est.dons.dao.impl;

import java.sql.*;
import ma.est.dons.dao.ConnexionBD;
import ma.est.dons.dao.DonDao;
import ma.est.dons.model.Don;

public class DonDaoImpl implements DonDao {
    @Override
    public boolean aDonneRecemment(int donneurId) throws SQLException {
        String sql = "SELECT 1 FROM don WHERE donneur_id=? "
                   + "AND date_don > CURDATE() - INTERVAL 3 MONTH";
        try (Connection c = ConnexionBD.ouvrir();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, donneurId);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        }
    }

    @Override
    public void ajouter(Don don) throws SQLException {
        String sql = "INSERT INTO don (donneur_id, date_don) VALUES (?, ?)";
        try (Connection c = ConnexionBD.ouvrir();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, don.getDonneurId());
            ps.setDate(2, Date.valueOf(don.getDateDon()));
            ps.executeUpdate();
        }
    }
}
