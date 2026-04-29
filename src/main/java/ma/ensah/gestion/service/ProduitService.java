package ma.ensah.gestion.service;

import ma.ensah.gestion.entity.Produit;
import java.util.List;
import java.util.Optional;

public interface ProduitService {
    Produit createProduit(Produit produit);
    Produit updateProduit(Produit produit);
    void deleteProduit(Long id);
    Optional<Produit> getProduitById(Long id);
    List<Produit> getAllProduits();
    boolean produitExists(Long id);
}