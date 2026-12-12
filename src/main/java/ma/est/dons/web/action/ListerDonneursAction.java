package ma.est.dons.web.action;

import jakarta.servlet.http.HttpServletRequest;
import ma.est.dons.service.DonneurService;

public class ListerDonneursAction implements Action {
    private final DonneurService service;

    public ListerDonneursAction(DonneurService service) { this.service = service; }

    @Override
    public String executer(HttpServletRequest req) throws Exception {
        req.setAttribute("donneurs", service.lister());
        return "donneurs";
    }
}
