package ma.est.dons.service.impl;

import java.sql.SQLException;
import java.time.LocalDate;
import ma.est.dons.dao.DonDao;
import ma.est.dons.model.Don;
import ma.est.dons.service.DonService;

public class DonServiceImpl implements DonService {
    private final DonDao dao;

    public DonServiceImpl(DonDao dao) { this.dao = dao; }

    @Override
    public void enregistrer(int donneurId) throws SQLException {
        if (dao.aDonneRecemment(donneurId)) {
            throw new IllegalArgumentException(
                    "Ce donneur a deja donne il y a moins de 3 mois");
        }
        Don don = new Don();
        don.setDonneurId(donneurId);
        don.setDateDon(LocalDate.now());
        dao.ajouter(don);
    }
}
