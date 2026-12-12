package ma.est.dons.web;

import java.util.HashMap;
import java.util.Map;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebListener;
import ma.est.dons.dao.impl.*;
import ma.est.dons.service.*;
import ma.est.dons.service.impl.*;
import ma.est.dons.web.action.*;

@WebListener
public class Demarrage implements ServletContextListener {
    @Override
    public void contextInitialized(ServletContextEvent e) {
        Map<String, Action> actions = new HashMap<>();
        VilleService villes = new VilleServiceImpl(new VilleDaoImpl());
        DonService dons = new DonServiceImpl(new DonDaoImpl());
        actions.put("POST /dons/ajouter", new AjouterDonAction(dons));

        // A
        // DonneurService donneurs = new DonneurServiceImpl(new DonneurDaoImpl());
        // actions.put("GET /donneurs", new ListerDonneursAction(donneurs));
        // actions.put("GET /donneurs/nouveau", new FormulaireDonneurAction(villes));
        // actions.put("POST /donneurs/ajouter", new AjouterDonneurAction(donneurs));

        // B
        // DemandeService demandes = new DemandeServiceImpl(new DemandeDaoImpl());
        // actions.put("GET /demandes/nouvelle", new FormulaireDemandeAction(villes));
        // actions.put("POST /demandes/ajouter", new AjouterDemandeAction(demandes));
        // actions.put("GET /demandes/resultats", new ResultatsDemandeAction(demandes));

        e.getServletContext().setAttribute("actions", actions);
    }
}
