package ma.est.dons.service;

import java.sql.SQLException;
import java.util.List;
import ma.est.dons.model.Donneur;

public interface DonneurService {
    List<Donneur> lister() throws SQLException;
    void ajouter(Donneur d) throws SQLException;
}
