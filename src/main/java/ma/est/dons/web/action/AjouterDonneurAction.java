package ma.est.dons.web.action;

import jakarta.servlet.http.HttpServletRequest;
import ma.est.dons.model.Donneur;
import ma.est.dons.model.GroupeSanguin;
import ma.est.dons.model.Ville;
import ma.est.dons.service.DonneurService;

public class AjouterDonneurAction implements Action {
    private final DonneurService service;

    public AjouterDonneurAction(DonneurService service) { this.service = service; }

    @Override
    public String executer(HttpServletRequest req) throws Exception {
        Ville v = new Ville();
        v.setId(Integer.parseInt(req.getParameter("villeId")));

        Donneur d = new Donneur();
        d.setNom(req.getParameter("nom"));
        d.setTelephone(req.getParameter("telephone"));
        d.setGroupe(GroupeSanguin.depuis(req.getParameter("groupe")));
        d.setVille(v);
        d.setDisponible(true);

        service.ajouter(d);
        return "redirect:/donneurs";
    }
}
