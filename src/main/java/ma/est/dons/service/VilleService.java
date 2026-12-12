package ma.est.dons.service;

import java.sql.SQLException;
import java.util.List;
import ma.est.dons.model.Ville;

public interface VilleService {
    List<Ville> lister() throws SQLException;
}
