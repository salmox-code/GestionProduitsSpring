package ma.ensah.gestion.controller;

import ma.ensah.gestion.entity.Produit;
import ma.ensah.gestion.service.ProduitService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import javax.validation.Valid;
import java.util.Optional;

@Controller
@RequestMapping("/produits")
public class ProduitController {
    
    @Autowired
    private ProduitService produitService;
    
    @GetMapping
    public String listeProduits(Model model) {
        model.addAttribute("produits", produitService.getAllProduits());
        return "liste-produits";
    }
    
    @GetMapping("/ajouter")
    public String showAddForm(Model model) {
        model.addAttribute("produit", new Produit());
        model.addAttribute("titre", "Ajouter un produit");
        return "formulaire-produit";
    }
    
    @PostMapping("/ajouter")
    public String addProduit(@Valid @ModelAttribute("produit") Produit produit, 
                             BindingResult result,
                             Model model,
                             RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            model.addAttribute("titre", "Ajouter un produit");
            return "formulaire-produit";
        }
        
        produitService.createProduit(produit);
        redirectAttributes.addFlashAttribute("successMessage", "Produit ajouté avec succès!");
        return "redirect:/produits";
    }
    
    @GetMapping("/modifier/{id}")
    public String showEditForm(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        Optional<Produit> produitOpt = produitService.getProduitById(id);
        
        if (produitOpt.isEmpty()) {
            redirectAttributes.addFlashAttribute("errorMessage", "Produit non trouvé!");
            return "redirect:/produits";
        }
        
        model.addAttribute("produit", produitOpt.get());
        model.addAttribute("titre", "Modifier le produit");
        return "formulaire-produit";
    }
    
    @PostMapping("/modifier/{id}")
    public String updateProduit(@PathVariable Long id,
                                @Valid @ModelAttribute("produit") Produit produit,
                                BindingResult result,
                                Model model,
                                RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            model.addAttribute("titre", "Modifier le produit");
            return "formulaire-produit";
        }
        
        produit.setId(id);
        produitService.updateProduit(produit);
        redirectAttributes.addFlashAttribute("successMessage", "Produit modifié avec succès!");
        return "redirect:/produits";
    }
    
    @GetMapping("/supprimer/{id}")
    public String deleteProduit(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        if (produitService.produitExists(id)) {
            produitService.deleteProduit(id);
            redirectAttributes.addFlashAttribute("successMessage", "Produit supprimé avec succès!");
        } else {
            redirectAttributes.addFlashAttribute("errorMessage", "Produit non trouvé!");
        }
        return "redirect:/produits";
    }
}