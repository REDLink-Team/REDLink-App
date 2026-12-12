package ma.est.dons.web.action;

import jakarta.servlet.http.HttpServletRequest;
import ma.est.dons.model.Demande;
import ma.est.dons.model.GroupeSanguin;
import ma.est.dons.model.Ville;
import ma.est.dons.service.DemandeService;

public class AjouterDemandeAction implements Action {
    private final DemandeService service;

    public AjouterDemandeAction(DemandeService service) { this.service = service; }

    @Override
    public String executer(HttpServletRequest req) throws Exception {
        Ville v = new Ville();
        v.setId(Integer.parseInt(req.getParameter("villeId")));

        Demande d = new Demande();
        d.setNomDemandeur(req.getParameter("nomDemandeur"));
        d.setTelephone(req.getParameter("telephone"));
        d.setGroupe(GroupeSanguin.depuis(req.getParameter("groupe")));
        d.setVille(v);

        int id = service.ajouter(d);
        return "redirect:/demandes/resultats?id=" + id;
    }
}
