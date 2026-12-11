package ma.est.dons.dao;

import java.sql.SQLException;
import ma.est.dons.model.Don;

public interface DonDao {
    boolean aDonneRecemment(int donneurId) throws SQLException;
    void ajouter(Don don) throws SQLException;
}
