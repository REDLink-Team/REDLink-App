package ma.est.dons.service.impl;

import java.sql.SQLException;
import java.util.List;
import ma.est.dons.dao.DonneurDao;
import ma.est.dons.model.Donneur;
import ma.est.dons.service.DonneurService;

public class DonneurServiceImpl implements DonneurService {
    private final DonneurDao dao;

    public DonneurServiceImpl(DonneurDao dao) { this.dao = dao; }

    @Override
    public List<Donneur> lister() throws SQLException {
        return dao.lister();
    }

    @Override
    public void ajouter(Donneur d) throws SQLException {
        if (d.getNom() == null || d.getNom().isBlank()) {
            throw new IllegalArgumentException("Nom obligatoire");
        }
        if (d.getTelephone() == null || d.getTelephone().isBlank()) {
            throw new IllegalArgumentException("Telephone obligatoire");
        }
        dao.ajouter(d);
    }
}
