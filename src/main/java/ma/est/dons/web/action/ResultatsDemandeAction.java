package ma.est.dons.web.action;

import jakarta.servlet.http.HttpServletRequest;
import ma.est.dons.model.Demande;
import ma.est.dons.service.DemandeService;

public class ResultatsDemandeAction implements Action {
    private final DemandeService service;

    public ResultatsDemandeAction(DemandeService service) { this.service = service; }

    @Override
    public String executer(HttpServletRequest req) throws Exception {
        int id = Integer.parseInt(req.getParameter("id"));
        Demande demande = service.trouver(id);
        if (demande == null) {
            throw new IllegalArgumentException("Demande introuvable");
        }
        req.setAttribute("donneurs", service.donneursEligibles(demande));
        return "resultats";
    }
}
