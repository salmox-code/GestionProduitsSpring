package ma.ensah.gestion.filter;

import java.io.IOException;
import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.FilterConfig;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

public class AuthorizationFilter implements Filter {
    
    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        System.out.println("AuthorizationFilter initialized");
    }
    
    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        
        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse resp = (HttpServletResponse) response;
        HttpSession session = req.getSession();
        
        String path = req.getRequestURI();
        String user = (String) session.getAttribute("user");
        String role = (String) session.getAttribute("role");
        
        System.out.println("AuthorizationFilter: " + path + " - user: " + user + " - role: " + role);
        
        // Vérifier si l'utilisateur est connecté
        if (user == null) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }
        
        // Vérifier les droits pour les actions ADMIN
        if (path.contains("/ajouter") || path.contains("/modifier") || path.contains("/supprimer")) {
            if (!"ADMIN".equals(role)) {
                resp.sendRedirect(req.getContextPath() + "/access-denied");
                return;
            }
        }
        
        chain.doFilter(request, response);
    }
    
    @Override
    public void destroy() {
        System.out.println("AuthorizationFilter destroyed");
    }
}