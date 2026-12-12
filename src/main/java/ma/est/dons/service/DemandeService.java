package ma.est.dons.service;

import java.sql.SQLException;
import java.util.List;
import ma.est.dons.model.Demande;
import ma.est.dons.model.Donneur;

public interface DemandeService {
    int ajouter(Demande d) throws SQLException;
    Demande trouver(int id) throws SQLException;
    List<Donneur> donneursEligibles(Demande d) throws SQLException;
}
