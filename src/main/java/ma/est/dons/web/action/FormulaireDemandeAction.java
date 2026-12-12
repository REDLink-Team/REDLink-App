package ma.est.dons.web.action;

import jakarta.servlet.http.HttpServletRequest;
import ma.est.dons.service.VilleService;

public class FormulaireDemandeAction implements Action {
    private final VilleService villes;

    public FormulaireDemandeAction(VilleService villes) { this.villes = villes; }

    @Override
    public String executer(HttpServletRequest req) throws Exception {
        req.setAttribute("villes", villes.lister());
        return "demande-form";
    }
}
