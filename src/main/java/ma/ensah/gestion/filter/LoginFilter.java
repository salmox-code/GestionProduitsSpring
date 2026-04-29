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

public class LoginFilter implements Filter {
    
    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        System.out.println("LoginFilter initialized");
    }
    
    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        
        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse resp = (HttpServletResponse) response;
        HttpSession session = req.getSession();
        
        String path = req.getRequestURI();
        String method = req.getMethod();
        
        System.out.println("LoginFilter: " + method + " " + path);
        
        // Requête POST vers /login (soumission formulaire)
        if (path.endsWith("/login") && "POST".equals(method)) {
            String username = req.getParameter("username");
            String password = req.getParameter("password");
            
            // Authentification simple
            if ("admin".equals(username) && "admin".equals(password)) {
                session.setAttribute("user", username);
                session.setAttribute("role", "ADMIN");
                resp.sendRedirect(req.getContextPath() + "/produits");
                return;
            } else if ("user".equals(username) && "user".equals(password)) {
                session.setAttribute("user", username);
                session.setAttribute("role", "USER");
                resp.sendRedirect(req.getContextPath() + "/produits");
                return;
            } else {
                req.setAttribute("error", "Nom d'utilisateur ou mot de passe incorrect");
                req.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(req, resp);
                return;
            }
        }
        
        // Requête GET vers /logout
        if (path.endsWith("/logout")) {
            session.invalidate();
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }
        
        chain.doFilter(request, response);
    }
    
    @Override
    public void destroy() {
        System.out.println("LoginFilter destroyed");
    }
}