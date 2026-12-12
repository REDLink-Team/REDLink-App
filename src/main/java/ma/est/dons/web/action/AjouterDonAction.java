package ma.est.dons.web.action;

import jakarta.servlet.http.HttpServletRequest;
import ma.est.dons.service.DonService;

public class AjouterDonAction implements Action {
    private final DonService service;

    public AjouterDonAction(DonService service) { this.service = service; }

    @Override
    public String executer(HttpServletRequest req) throws Exception {
        int donneurId = Integer.parseInt(req.getParameter("donneurId"));
        service.enregistrer(donneurId);
        return "redirect:/donneurs";
    }
}
