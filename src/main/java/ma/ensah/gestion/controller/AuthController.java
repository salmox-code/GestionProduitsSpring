package ma.ensah.gestion.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class AuthController {
    
    @GetMapping("/login")
    public String login(Model model) {
        return "login";
    }
    
    @GetMapping("/register")
    public String showRegisterForm() {
        return "register";
    }
    
    @PostMapping("/register")
    public String register(@RequestParam String username, 
                           @RequestParam String password,
                           RedirectAttributes redirectAttributes) {
        
        // Validation simple
        if (username == null || username.trim().isEmpty()) {
            redirectAttributes.addFlashAttribute("error", "Le nom d'utilisateur est obligatoire");
            return "redirect:/register";
        }
        
        if (password == null || password.trim().isEmpty()) {
            redirectAttributes.addFlashAttribute("error", "Le mot de passe est obligatoire");
            return "redirect:/register";
        }
        
        // TODO: Sauvegarder l'utilisateur dans la base de données
        // Pour l'instant, on affiche juste un message
        
        redirectAttributes.addFlashAttribute("successMessage", "Inscription réussie ! Veuillez vous connecter.");
        return "redirect:/login";
    }
    
    @GetMapping("/access-denied")
    public String accessDenied() {
        return "access-denied";
    }
}