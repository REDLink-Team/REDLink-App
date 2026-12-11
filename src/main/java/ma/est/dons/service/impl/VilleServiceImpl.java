package ma.est.dons.service.impl;

import java.sql.SQLException;
import java.util.List;
import ma.est.dons.dao.VilleDao;
import ma.est.dons.model.Ville;
import ma.est.dons.service.VilleService;

public class VilleServiceImpl implements VilleService {
    private final VilleDao dao;

    public VilleServiceImpl(VilleDao dao) { this.dao = dao; }

    @Override
    public List<Ville> lister() throws SQLException {
        return dao.lister();
    }
}
