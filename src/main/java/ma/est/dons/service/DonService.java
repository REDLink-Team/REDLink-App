package ma.est.dons.service;

import java.sql.SQLException;

public interface DonService {
    void enregistrer(int donneurId) throws SQLException;
}
