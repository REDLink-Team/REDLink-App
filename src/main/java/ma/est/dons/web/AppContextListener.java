package ma.est.dons.web;

import java.util.HashMap;
import java.util.Map;
import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;
import ma.est.dons.dao.impl.DemandeDaoImpl;
import ma.est.dons.dao.impl.DonDaoImpl;
import ma.est.dons.dao.impl.DonneurDaoImpl;
import ma.est.dons.dao.impl.VilleDaoImpl;
import ma.est.dons.service.impl.DemandeServiceImpl;
import ma.est.dons.service.impl.DonServiceImpl;
import ma.est.dons.service.impl.DonneurServiceImpl;
import ma.est.dons.service.impl.VilleServiceImpl;
import ma.est.dons.web.action.Action;
import ma.est.dons.web.action.AjouterDemandeAction;
import ma.est.dons.web.action.AjouterDonAction;
import ma.est.dons.web.action.AjouterDonneurAction;
import ma.est.dons.web.action.FormulaireDemandeAction;
import ma.est.dons.web.action.FormulaireDonneurAction;
import ma.est.dons.web.action.ListerDonneursAction;
import ma.est.dons.web.action.ResultatsDemandeAction;

@WebListener
public class AppContextListener implements ServletContextListener {

    @Override
    public void contextInitialized(ServletContextEvent sce) {
        VilleServiceImpl villeService = new VilleServiceImpl(new VilleDaoImpl());
        DonneurServiceImpl donneurService = new DonneurServiceImpl(new DonneurDaoImpl());
        DemandeServiceImpl demandeService = new DemandeServiceImpl(new DemandeDaoImpl());
        DonServiceImpl donService = new DonServiceImpl(new DonDaoImpl());

        Map<String, Action> actions = new HashMap<>();

        // --- DONNEURS ---
        actions.put("GET /donneurs", new ListerDonneursAction(donneurService));
        actions.put("GET /donneurs/new", new FormulaireDonneurAction(villeService));
        actions.put("GET /donneurs/ajouter", new FormulaireDonneurAction(villeService));
        actions.put("GET /donneurs/nouveau", new FormulaireDonneurAction(villeService));
        actions.put("GET /donneurs/nouvelle", new FormulaireDonneurAction(villeService));
        actions.put("POST /donneurs", new AjouterDonneurAction(donneurService));
        actions.put("POST /donneurs/ajouter", new AjouterDonneurAction(donneurService));
        actions.put("POST /donneurs/nouveau", new AjouterDonneurAction(donneurService));
        actions.put("POST /donneurs/nouvelle", new AjouterDonneurAction(donneurService));

        // --- DEMANDES ---
        actions.put("GET /demandes/new", new FormulaireDemandeAction(villeService));
        actions.put("GET /demandes/ajouter", new FormulaireDemandeAction(villeService));
        actions.put("GET /demandes/nouvelle", new FormulaireDemandeAction(villeService));
        actions.put("GET /demandes/nouveau", new FormulaireDemandeAction(villeService));
        actions.put("POST /demandes", new AjouterDemandeAction(demandeService));
        actions.put("POST /demandes/ajouter", new AjouterDemandeAction(demandeService));
        actions.put("POST /demandes/nouvelle", new AjouterDemandeAction(demandeService));
        actions.put("POST /demandes/nouveau", new AjouterDemandeAction(demandeService));
        actions.put("GET /demandes/resultat", new ResultatsDemandeAction(demandeService));
        actions.put("GET /demandes/resultats", new ResultatsDemandeAction(demandeService));

        // --- DONS ---
        actions.put("POST /dons", new AjouterDonAction(donService));

        sce.getServletContext().setAttribute("actions", actions);
    }

    @Override
    public void contextDestroyed(ServletContextEvent sce) {
    }
}
