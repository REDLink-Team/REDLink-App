package ma.est.dons.dao;

import java.sql.SQLException;
import java.util.List;
import ma.est.dons.model.Donneur;

public interface DonneurDao {
    List<Donneur> lister() throws SQLException;
    void ajouter(Donneur d) throws SQLException;
}
