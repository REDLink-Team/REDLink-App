package ma.est.dons.service.impl;

import java.sql.SQLException;
import java.util.List;
import ma.est.dons.dao.DemandeDao;
import ma.est.dons.model.Demande;
import ma.est.dons.model.Donneur;
import ma.est.dons.service.DemandeService;

public class DemandeServiceImpl implements DemandeService {
    private final DemandeDao dao;

    public DemandeServiceImpl(DemandeDao dao) { this.dao = dao; }

    @Override
    public int ajouter(Demande d) throws SQLException {
        if (d.getNomDemandeur() == null || d.getNomDemandeur().isBlank()) {
            throw new IllegalArgumentException("Nom obligatoire");
        }
        if (d.getTelephone() == null || d.getTelephone().isBlank()) {
            throw new IllegalArgumentException("Telephone obligatoire");
        }
        return dao.ajouter(d);
    }

    @Override
    public Demande trouver(int id) throws SQLException {
        return dao.trouver(id);
    }

    @Override
    public List<Donneur> donneursEligibles(Demande d) throws SQLException {
        return dao.donneursEligibles(d);
    }
}
