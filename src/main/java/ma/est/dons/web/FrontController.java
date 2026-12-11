package ma.est.dons.web;

import java.io.IOException;
import java.util.Map;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import ma.est.dons.web.action.Action;

@WebServlet("/app/*")
public class FrontController extends HttpServlet {
    @Override
    protected void service(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        Map<?, ?> actions = (Map<?, ?>)
                getServletContext().getAttribute("actions");
        Action action = (Action) actions.get(req.getMethod() + " " +
                req.getPathInfo());
        if (action == null) {
            res.sendError(404);
            return;
        }
        try {
            String vue = action.executer(req);
            if (vue.startsWith("redirect:")) {
                res.sendRedirect(req.getContextPath() + "/app" +
                        vue.substring(9));
            } else {
                req.getRequestDispatcher("/WEB-INF/vues/" + vue +
                        ".jsp").forward(req, res);
            }
        } catch (IllegalArgumentException e) {
            res.sendError(400, e.getMessage());
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}
