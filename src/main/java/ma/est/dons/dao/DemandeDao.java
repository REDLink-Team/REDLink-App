package ma.est.dons.dao;

import java.sql.SQLException;
import java.util.List;
import ma.est.dons.model.Demande;
import ma.est.dons.model.Donneur;

public interface DemandeDao {
    int ajouter(Demande d) throws SQLException;   // retourne le nouvel id
    Demande trouver(int id) throws SQLException;
    List<Donneur> donneursEligibles(Demande d) throws SQLException;
}
