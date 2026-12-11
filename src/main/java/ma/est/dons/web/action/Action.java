package ma.est.dons.web.action;

import jakarta.servlet.http.HttpServletRequest;

public interface Action {
    // retourne le nom d'une vue, ou "redirect:/chemin"
    String executer(HttpServletRequest req) throws Exception;
}
