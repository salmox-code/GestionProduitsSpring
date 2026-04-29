package ma.ensah.gestion.config;

import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import ma.ensah.gestion.filter.LoginFilter;
import ma.ensah.gestion.filter.AuthorizationFilter;
import org.springframework.web.servlet.support.AbstractAnnotationConfigDispatcherServletInitializer;

public class WebAppInitializer extends AbstractAnnotationConfigDispatcherServletInitializer {
    
    @Override
    protected Class<?>[] getRootConfigClasses() {
        return new Class<?>[] { AppConfig.class, JpaConfig.class };
    }
    
    @Override
    protected Class<?>[] getServletConfigClasses() {
        return new Class<?>[] { WebConfig.class };
    }
    
    @Override
    protected String[] getServletMappings() {
        return new String[] { "/" };
    }
    
    @Override
    public void onStartup(ServletContext servletContext) throws ServletException {
        super.onStartup(servletContext);
        
        // Enregistrer le filtre de login
        servletContext.addFilter("LoginFilter", new LoginFilter())
            .addMappingForUrlPatterns(null, false, "/login", "/logout");
        
        // Enregistrer le filtre d'autorisation
        servletContext.addFilter("AuthorizationFilter", new AuthorizationFilter())
            .addMappingForUrlPatterns(null, false, "/produits/*");
        
        System.out.println("=== Filtres enregistrés ===");
    }
}