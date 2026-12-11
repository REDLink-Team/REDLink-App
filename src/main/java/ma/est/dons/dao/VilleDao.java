package ma.est.dons.dao;

import java.sql.SQLException;
import java.util.List;
import ma.est.dons.model.Ville;

public interface VilleDao {
    List<Ville> lister() throws SQLException;
}
